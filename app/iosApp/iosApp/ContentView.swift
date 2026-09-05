import SwiftUI

struct ContentView: View {
    var body: some View {
        // 应用入口页：与 Android 宿主 MainActivity onAttach 传入的 "HomePage" 保持一致
        KuiklyRenderViewPage(pageName: "HomePage", data: [:])
            .ignoresSafeArea()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
