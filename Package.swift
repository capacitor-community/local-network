// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorCommunityLocalNetwork",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapacitorCommunityLocalNetwork",
            targets: ["LocalNetworkPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "LocalNetworkPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/LocalNetworkPlugin"),
        .testTarget(
            name: "LocalNetworkPluginTests",
            dependencies: ["LocalNetworkPlugin"],
            path: "ios/Tests/LocalNetworkPluginTests")
    ]
)
