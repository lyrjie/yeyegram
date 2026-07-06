import Shared
import SwiftUI

@main
struct iOSApp: App {

    init() {
        InitializerKt.doInitKoin()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
