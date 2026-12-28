插件 {
id("com.android.application")
id(
}
android {
命名空间 =com.mini.frontend
compileSdk =34
    默认配置 {
applicationId = com.mini.frontend
minSdk =21
targetSdk =34
versionCode =1
versionName ="1.0"
    }
    编译选项 {
sourceCompatibility = JavaVersion.VERSION_17
targetCompatibility = JavaVersion.VERSION_17
    }
kotlinOptions { jvmTarget ="17" }
}
依赖项 {
实现(androidx.appcompat:appcompat:1.6.1)
实现("androidx.recyclerview:recyclerview:1.3.2")
}
