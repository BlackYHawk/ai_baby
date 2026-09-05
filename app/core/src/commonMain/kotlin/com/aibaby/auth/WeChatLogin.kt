package com.aibaby.auth

import com.aibaby.utils.PlatformUtils
import com.aibaby.utils.currentTimeMillis
import com.tencent.kuikly.core.pager.Pager

/**
 * 微信登录统一入口。
 *
 * - APP 场景：接入微信开放平台 SDK（com.tencent.mm.opensdk），通过 IWXAPI 拉起微信授权页，
 *   在 WXEntryActivity.onResp 中拿到 code，再请求后端换取登录态。
 * - 小程序场景：调用小程序官方 API（wx.login）获取 login code，交由后端校验。
 *
 * 说明：当前仓库未集成微信 SDK / 小程序桥接模块，这里以模拟回调演示完整流程。
 * 接入真实 SDK 时，只需在对应分支把 simulateSuccess(...) 替换为真实调用即可。
 */
object WeChatLogin {

    fun login(
        pager: Pager,
        onSuccess: (code: String) -> Unit,
        onCancel: () -> Unit = {},
        onError: (msg: String) -> Unit = {}
    ) {
        if (PlatformUtils.isMiniApp()) {
            loginMiniApp(pager, onSuccess, onCancel, onError)
        } else {
            loginApp(pager, onSuccess, onCancel, onError)
        }
    }

    /** APP：真实接入（Android）—— 拉起微信授权 */
    private fun loginApp(
        pager: Pager,
        onSuccess: (String) -> Unit,
        onCancel: () -> Unit,
        onError: (String) -> Unit
    ) {
        // === 真实接入示例（需引入微信开放 SDK 依赖）===
        // val api = WXAPIFactory.createWXAPI(context, APP_ID, true)
        // api.registerApp(APP_ID)
        // val req = SendAuth.Req().apply { scope = "snsapi_userinfo"; state = "aibaby" }
        // api.sendReq(req)  // 拉起微信授权页
        // 授权结果在 WXEntryActivity.onResp(BaseResp) 回调：
        //   if (resp is SendAuth.Resp) backend.loginByWeChat(resp.code)
        simulateSuccess(onSuccess)
    }

    /** 小程序：真实接入 —— 调用官方 wx.login 获取 code */
    private fun loginMiniApp(
        pager: Pager,
        onSuccess: (String) -> Unit,
        onCancel: () -> Unit,
        onError: (String) -> Unit
    ) {
        // === 真实接入示例（微信小程序）===
        // wx.login({
        //     success(res) { if (res.code != null) backend.loginByWeChat(res.code) }
        //     fail(err)    { onError(err.errMsg) }
        // })
        simulateSuccess(onSuccess)
    }

    /** 临时模拟成功回调，真实环境请移除 */
    private fun simulateSuccess(onSuccess: (String) -> Unit) {
        onSuccess("wx_mock_code_${currentTimeMillis()}")
    }
}
