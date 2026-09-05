import XCTest

/// iOS 端功能一致性冒烟测试：与 Android/鸿蒙模拟器上人工验证的路径保持一致。
/// 说明：Kuikly 的文本控件将富文本整体暴露为一个 label（含 emoji 与描述文案），
/// 因此用 CONTAINS 谓词匹配关键字；可点击的 CTA 文本会暴露为 Button。
final class NavigationTests: XCTestCase {

    /// 卡片：富文本 StaticText（如 '🤰, 孕期跟踪, 孕周计算…'）
    private func card(containing keyword: String, in app: XCUIApplication) -> XCUIElement {
        app.staticTexts.containing(NSPredicate(format: "label CONTAINS %@", keyword)).firstMatch
    }

    /// CTA：可点击文本暴露为 Button，兜底 StaticText
    private func cta(containing keyword: String, in app: XCUIApplication) -> XCUIElement {
        let button = app.buttons.containing(NSPredicate(format: "label CONTAINS %@", keyword)).firstMatch
        if button.exists { return button }
        return app.staticTexts.containing(NSPredicate(format: "label CONTAINS %@", keyword)).firstMatch
    }

    private func launchAndWaitForOnboarding() -> XCUIApplication {
        let app = XCUIApplication()
        app.launch()
        XCTAssertTrue(card(containing: "孕妈伴侣", in: app).waitForExistence(timeout: 30), "首屏应显示引导页")
        return app
    }

    /// 首屏(模式选择) → 点击「孕期跟踪」卡片 → 进入孕期 Guest 页(出现登录 CTA)
    func testModeCardNavigatesToPregnancyGuestPage() {
        let app = launchAndWaitForOnboarding()

        let pregnancyCard = card(containing: "孕期跟踪", in: app)
        XCTAssertTrue(pregnancyCard.waitForExistence(timeout: 30), "首屏应显示模式选择卡片")
        pregnancyCard.tap()

        XCTAssertTrue(cta(containing: "登录开启孕期之旅", in: app).waitForExistence(timeout: 20),
                      "点击卡片后应跳转到孕期 Guest 页")
    }

    /// 首屏 → 「备孕调理」 → 备孕 Guest 页
    func testModeCardNavigatesToPreconceptionGuestPage() {
        let app = launchAndWaitForOnboarding()

        let card = card(containing: "备孕调理", in: app)
        XCTAssertTrue(card.waitForExistence(timeout: 30))
        card.tap()

        XCTAssertTrue(cta(containing: "登录开启备孕之旅", in: app).waitForExistence(timeout: 20),
                      "点击备孕卡片后应跳转到备孕 Guest 页")
    }

    /// 首屏 → 「宝宝成长」 → 宝宝 Guest 页（登录 CTA 为「手机号注册 / 登录」）
    func testModeCardNavigatesToBabyGuestPage() {
        let app = launchAndWaitForOnboarding()

        let card = card(containing: "宝宝成长", in: app)
        XCTAssertTrue(card.waitForExistence(timeout: 30))
        card.tap()

        XCTAssertTrue(cta(containing: "手机号注册 / 登录", in: app).waitForExistence(timeout: 20),
                      "点击宝宝卡片后应跳转到宝宝 Guest 页")
    }
}
