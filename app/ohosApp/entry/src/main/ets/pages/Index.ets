import { KRNativeRenderController, KRRecord, Kuikly } from '@kuikly-open/render';
import globalNativeManager from '../kuikly/MyNativeManager';
import { KuiklyViewDelegate } from '../kuikly/KuiklyViewDelegate';
import pasteboard from '@ohos.pasteboard';
import { BusinessError } from '@ohos.base';
import router from '@ohos.router';
import { hilog } from '@kit.PerformanceAnalysisKit';
import { ContextCodeHandler } from '../kuikly/ContextCodeHandler';

/**
 * Kuikly 页面承载容器：所有跨端页面统一在此以 pageName 加载。
 * 首屏默认 HomePage（与 Android 端 MainActivity onAttach 的页面名一致）。
 */
@Entry
@Component
struct Index {
  private kuiklyViewDelegate = new KuiklyViewDelegate();
  private kuiklyController: KRNativeRenderController | null = null;
  private pageName: string | null = null;
  private pageData?: KRRecord;
  private contextCode: string = '';
  private contextCodeHandler: ContextCodeHandler = new ContextCodeHandler();
  @State showKuikly: boolean = false;

  aboutToAppear(): void {
    const params = router.getParams() as Record<string, Object>;
    this.pageName = (params?.pageName as string) ?? 'HomePage';
    this.pageData = (params?.pageData as KRRecord | null) ?? {};
    if (this.contextCodeHandler.isNeedGetContextCode(params)) {
      this.contextCodeHandler.handleGetContextCode(getContext(), params, (contextCode) => {
        this.contextCode = contextCode;
        this.showKuikly = true;
      }, (stack) => {
        this.showExceptionDialog(stack);
      });
    } else {
      this.showKuikly = true;
    }
  }

  onPageShow(): void {
    this.kuiklyViewDelegate.pageDidAppear();
  }

  onPageHide(): void {
    this.kuiklyViewDelegate.pageDidDisappear();
  }

  build() {
    Stack({ alignContent: Alignment.TopStart }) {
      if (this.showKuikly) {
        Kuikly({
          pageName: this.pageName ?? 'HomePage',
          pageData: this.pageData ?? {},
          delegate: this.kuiklyViewDelegate,
          contextCode: this.contextCode,
          useOhSharedPreferences: true,
          executeMode: this.contextCodeHandler.getExecuteMode(this.contextCode),
          onControllerReadyCallback: (controller) => {
            this.kuiklyController = controller;
            controller.registerExceptionCallback((executeMode, stack) => {
              this.showExceptionDialog(stack);
              const stackInfo: KRRecord = JSON.parse(stack);
              // 逐行打印避免被截断
              stackInfo['stack'].toString().split('\n').forEach((it) => {
                hilog.error(0x0000, 'AIBaby', '%{public}s', it);
              });
            });
          },
          nativeManager: globalNativeManager,
        });
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Color.Transparent)
    .expandSafeArea([SafeAreaType.KEYBOARD]);
  }

  private showExceptionDialog(stack: string) {
    AlertDialog.show({
      title: '未捕获异常',
      message: stack,
      autoCancel: true,
      alignment: DialogAlignment.Bottom,
      offset: { dx: 0, dy: -20 },
      gridCount: 3,
      confirm: {
        value: '复制',
        style: DialogButtonStyle.HIGHLIGHT,
        action: () => {
          let pasteData: pasteboard.PasteData = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, stack);
          let systemPasteboard: pasteboard.SystemPasteboard = pasteboard.getSystemPasteboard();
          systemPasteboard.setData(pasteData).then(() => {
            console.info('Succeeded in setting PasteData.');
          }).catch((err: BusinessError) => {
            console.error('Failed to set PasteData. Cause: ' + err.message);
          });
        }
      },
      onWillDismiss: (dismissDialogAction: DismissDialogAction) => {
        if (dismissDialogAction.reason == DismissReason.PRESS_BACK) {
          dismissDialogAction.dismiss();
        }
      }
    });
  }
}
