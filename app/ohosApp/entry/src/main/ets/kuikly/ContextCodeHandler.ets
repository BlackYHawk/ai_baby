import { KRRenderExecuteModeBase, KRRenderNativeMode } from '@kuikly-open/render';

/**
 * Native 模式直连：业务 so 随 hap 打包，无需动态下发 contextCode。
 */
export class ContextCodeHandler {
  isNeedGetContextCode(params: Record<string, Object>) {
    return false;
  }

  handleGetContextCode(context: Context, params: Record<string, Object>, callback: (contextCodeParam: string) => void,
    exceptionCallback: (stack: string) => void) {
  }

  getExecuteMode(contextCode: string): KRRenderExecuteModeBase {
    return KRRenderNativeMode.Native;
  }
}
