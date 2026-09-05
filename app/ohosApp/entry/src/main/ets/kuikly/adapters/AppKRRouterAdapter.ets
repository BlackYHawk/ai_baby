import { IKRRouterAdapter, KRRecord } from '@kuikly-open/render';
import router from '@ohos.router';
import { common } from '@kit.AbilityKit';

/**
 * Kuikly 页面路由适配器：Kotlin 侧 RouterModule.openPage / closePage 最终落到这里。
 * 所有 Kuikly 页面统一通过 pages/Index 承载，以 pageName 区分。
 */
export class AppKRRouterAdapter implements IKRRouterAdapter {
  openPage(context: common.UIAbilityContext, pageName: string, pageData: KRRecord): void {
    router.pushUrl({
      url: 'pages/Index',
      params: {
        pageName,
        pageData
      }
    });
  }

  closePage(context: common.UIAbilityContext): void {
    router.back();
  }
}
