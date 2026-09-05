import Foundation
import SwiftUI

/// 将 Kuikly 页面以 UIViewController 粒度嵌入 SwiftUI
struct KuiklyRenderViewPage: UIViewControllerRepresentable {
    var pageName: String
    var data: Dictionary<String, Any>

    func makeUIViewController(context: Context) -> UINavigationController {
        UINavigationController(rootViewController: kuiklyPage())
    }

    func kuiklyPage() -> KuiklyRenderViewController {
        KuiklyRenderViewController(pageName: pageName, pageData: data)
    }

    func updateUIViewController(_ uiViewController: UINavigationController, context: Context) {}
}
