import { KuiklyNativeManager } from '@kuikly-open/render';
import Napi from 'libkuikly_entry.so';

class MyNativeManager extends KuiklyNativeManager {
  loadNative(): number {
    // 调用 Napi 接口初始化 Kuikly Native 运行时
    return Napi.initKuikly();
  }
}

// 导出一个全局的 KuiklyNativeManager 实例给 Kuikly 页面共用
const globalNativeManager = new MyNativeManager();

export default globalNativeManager;
