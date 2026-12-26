# MiCTS

[![Stars](https://img.shields.io/github/stars/parallelcc/MiCTS)](https://github.com/parallelcc/MiCTS) [![Downloads](https://img.shields.io/github/downloads/mbv06/MiCTS/total)](https://github.com/mbv06/MiCTS/releases) [![Release](https://img.shields.io/github/v/release/mbv06/MiCTS)](https://github.com/mbv06/MiCTS/releases/latest) [![DeepWiki](https://img.shields.io/badge/DeepWiki-parallelcc%2FMiCTS-blue.svg?logo=data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACwAAAAyCAYAAAAnWDnqAAAAAXNSR0IArs4c6QAAA05JREFUaEPtmUtyEzEQhtWTQyQLHNak2AB7ZnyXZMEjXMGeK/AIi+QuHrMnbChYY7MIh8g01fJoopFb0uhhEqqcbWTp06/uv1saEDv4O3n3dV60RfP947Mm9/SQc0ICFQgzfc4CYZoTPAswgSJCCUJUnAAoRHOAUOcATwbmVLWdGoH//PB8mnKqScAhsD0kYP3j/Yt5LPQe2KvcXmGvRHcDnpxfL2zOYJ1mFwrryWTz0advv1Ut4CJgf5uhDuDj5eUcAUoahrdY/56ebRWeraTjMt/00Sh3UDtjgHtQNHwcRGOC98BJEAEymycmYcWwOprTgcB6VZ5JK5TAJ+fXGLBm3FDAmn6oPPjR4rKCAoJCal2eAiQp2x0vxTPB3ALO2CRkwmDy5WohzBDwSEFKRwPbknEggCPB/imwrycgxX2NzoMCHhPkDwqYMr9tRcP5qNrMZHkVnOjRMWwLCcr8ohBVb1OMjxLwGCvjTikrsBOiA6fNyCrm8V1rP93iVPpwaE+gO0SsWmPiXB+jikdf6SizrT5qKasx5j8ABbHpFTx+vFXp9EnYQmLx02h1QTTrl6eDqxLnGjporxl3NL3agEvXdT0WmEost648sQOYAeJS9Q7bfUVoMGnjo4AZdUMQku50McDcMWcBPvr0SzbTAFDfvJqwLzgxwATnCgnp4wDl6Aa+Ax283gghmj+vj7feE2KBBRMW3FzOpLOADl0Isb5587h/U4gGvkt5v60Z1VLG8BhYjbzRwyQZemwAd6cCR5/XFWLYZRIMpX39AR0tjaGGiGzLVyhse5C9RKC6ai42ppWPKiBagOvaYk8lO7DajerabOZP46Lby5wKjw1HCRx7p9sVMOWGzb/vA1hwiWc6jm3MvQDTogQkiqIhJV0nBQBTU+3okKCFDy9WwferkHjtxib7t3xIUQtHxnIwtx4mpg26/HfwVNVDb4oI9RHmx5WGelRVlrtiw43zboCLaxv46AZeB3IlTkwouebTr1y2NjSpHz68WNFjHvupy3q8TFn3Hos2IAk4Ju5dCo8B3wP7VPr/FGaKiG+T+v+TQqIrOqMTL1VdWV1DdmcbO8KXBz6esmYWYKPwDL5b5FA1a0hwapHiom0r/cKaoqr+27/XcrS5UwSMbQAAAABJRU5ErkJggg==)](https://deepwiki.com/parallelcc/MiCTS)

[English](/README.md)&nbsp;&nbsp;|&nbsp;&nbsp;简体中文&nbsp;&nbsp;|&nbsp;&nbsp;[Русский](/README_ru.md)&nbsp;&nbsp;|&nbsp;&nbsp;[Türkçe](/README_tr.md)&nbsp;&nbsp;|&nbsp;&nbsp;[فارسی](/README_fa.md)

在任意Android 9–16设备上触发圈定即搜（Circle to Search）功能

*本应用只负责触发圈定即搜，无法处理触发成功后可能出现的问题*

## 关于本分支

本项目是[parallelcc/MiCTS](https://github.com/parallelcc/MiCTS)的分支，让MiCTS在原版只会提示“触发失败！”的手机上也能**免root**稳定使用。主要在搭载ColorOS国行版（Android 17）的一加手机上开发和测试。

相比原版新增：

- **恢复助理服务。** ColorOS国行版可能不会配置Google的助理服务，导致无法触发。MiCTS会自行重新配置，需要通过adb授予一项权限，参见[授权方法](#提示助理服务未配置)
- **显示问题所在并协助修复。** 设置中的状态一栏会显示缺少什么，“修复”按钮会打开对应的系统页面。如果尚未将Google设为默认助理，首次打开时也会引导设置
- **免root长按主屏幕键触发。** 在ColorOS的按键导航下可稳定使用，手势导航下为实验性支持，参见[设置方法](#免root长按主屏幕键触发圈定即搜)
- **截取正确的画面。** 磁贴会等通知栏收起后再触发，带延迟的触发也不再截到黑屏
- **最小化圈定即搜后仍可触发。** Google可能会保留旧会话并忽略新的触发，因此MiCTS会先关闭旧会话

LSPosed（root）功能与原版相同。

下载：[最新版本](https://github.com/mbv06/MiCTS/releases/latest)。签名与原版不同，请先卸载原版MiCTS。

## 使用方法

1. 安装最新版[Google](https://play.google.com/store/apps/details?id=com.google.android.googlequicksearchbox)应用，开启自启动，关闭后台限制，将默认助理应用设置为Google


2. 安装并打开MiCTS
    - 如果幸运的话，在不需要root的情况下，打开MiCTS就会直接触发圈定即搜
    - 如果没有反应，大概率是因为Google对你的设备禁用了圈定即搜功能（可以通过在Logcat日志中查找`Omni invocation failed: not enabled`确认），在有root的情况下，可以尝试以下方法：
        - 在LSPosed里激活模块，在[MiCTS设置](#进入设置的方式)里开启`Google机型伪装`后，强制重启Google
        - 如果还是不行，使用[GMS-Flags](https://github.com/polodarb/GMS-Flags)，将`com.google.android.apps.search.omnient.device`的flag`45631784`设为true


3. 设置触发方式
    - 打开MiCTS即可触发，因此可以利用其他软件，比如悬浮球、Xposed Edge、ShortX等，将动作设置为打开MiCTS，实现自定义触发方式
    - MiCTS提供了一个触发磁贴，可将其添加到快速设置面板里，通过点击磁贴触发
    - 免root时，MiCTS可以通过长按主屏幕键触发圈定即搜：按键导航下可稳定使用，ColorOS的手势导航下借助“小布识屏”实验性支持。详见[免root长按主屏幕键触发圈定即搜](#免root长按主屏幕键触发圈定即搜)
    - 对于小米设备，MiCTS内置了长按小白条触发和长按Home键触发的功能，可以在MiCTS设置里开启（安装MiCTS后需要激活模块并重启手机才能使用）
    - 对于Android版本>=13的三星设备，可以从[三星应用商店](https://galaxystore.samsung.com/detail/com.samsung.android.app.routineplus)或[Good Lock](https://galaxystore.samsung.com/detail/com.samsung.android.goodlock)里下载安装“日常程序+”，然后在“设置-模式和日常程序”里，创建日常程序通过按钮操作实现长按电源按钮等方式来启动MiCTS

## 设置

### 进入设置的方式
- 长按MiCTS应用图标，出现设置选项，点击进入
- 从LSPosed模块页面，点击MiCTS，再点击设置图标进入
- 长按快速设置面板的磁贴进入

### 应用设置
- 状态：系统是否已配置助理服务、MiCTS是否有权限自行配置，以及是否允许助理访问屏幕（未开启时Google会拒绝圈定即搜）。点击“i”查看说明，其中的“助理设置”按钮可打开助理选择和屏幕访问设置。服务未配置且已有权限时会出现“修复”按钮
- 长按触发圈定即搜：长按主屏幕键（手势导航下为长按手势指示条）触发圈定即搜，默认关闭。开关下方显示当前导航方式的说明，以及无障碍服务、自启动、手势指示条和“小布识屏”的检查结果。“修复”按钮会直接切换“小布识屏”设置（需已授予WRITE_SECURE_SETTINGS权限）或打开对应的设置页面。详见[免root长按主屏幕键触发圈定即搜](#免root长按主屏幕键触发圈定即搜)
- 默认触发延迟：通过打开MiCTS触发的延迟。建议保持0ms（默认）：圈定即搜会在桌面的打开动画开始之前触发，较短的延迟可能会截到该动画
- 磁贴触发延迟：通过点击快速设置面板的磁贴触发的延迟。从通知栏收起时开始计算，一般保持0ms（默认）即可，仅当仍截到通知栏时再调大
- 异步触发：无需开启。磁贴触发和带延迟的触发本来就不会阻塞屏幕，延迟为0ms时开关没有区别

### 模块设置
需要在LSPosed里激活模块

- 系统触发服务：触发所使用的系统服务，只会显示当前支持的选项，依赖作用域选择系统框架
   - VIS：支持Android 9–16，需要将默认助理应用设置为Google，触发时一些设备的屏幕边缘会闪，没有激活模块的情况下只能使用此服务
   - CSHelper：支持Android 14 QPR3及以上，不需要设置默认助理应用，触发时屏幕边缘不会闪
   - CSService：支持Android 15及以上，圈定即搜专用的服务，效果同CSHelper


- 长按小白条触发：仅支持小米设备，依赖作用域选择系统桌面


- 长按Home键触发：仅支持小米设备，依赖作用域选择系统框架

 
- Google机型伪装：依赖作用域选择Google
   - 制造商：修改Google读取到的ro.product.manufacturer
   - 品牌：修改Google读取到的ro.product.brand
   - 型号：修改Google读取到的ro.product.model
   - 设备：修改Google读取到的ro.product.device 

## 常见问题

### 提示“触发失败！”

大概率是没有将Google设为默认助理，检查一下

### 提示“助理服务未配置”

已将Google设为默认助理，但系统没有连接它的服务，例如ColorOS国行版重启后就会出现。通过adb授予一次权限后，MiCTS可以自行恢复该服务：

```
adb shell pm grant com.parallelc.micts android.permission.WRITE_SECURE_SETTINGS
```

ColorOS国行版会拒绝这条命令。此时请将以下命令连续执行两次；首次安装时 `-g` 不会授予该权限，只有更新时才会：

```
adb install -r -g MiCTS.apk
```

将MiCTS更新到新版本时，ColorOS国行版会使该权限失效，因此请同样使用 `adb install -r -g MiCTS.apk` 安装更新（应用已安装，执行一次即可）

可以在MiCTS设置的“状态”一栏查看当前情况

### 免root长按主屏幕键触发圈定即搜

在ColorOS上，长按主屏幕键不会唤起默认助理，因此MiCTS通过自己的无障碍服务感知长按。该服务不读取屏幕上的任何内容。

- **按键导航**可稳定使用：长按主屏幕键直接打开圈定即搜，短按仍返回桌面
- **手势导航**为实验性功能，可能不稳定。ColorOS只会把长按手势指示条交给“小布识屏”，因此MiCTS会等它打开后将其关闭，再打开圈定即搜：先出现小布的动画，几秒后才出现圈定即搜。仅在“小布识屏”能打开的地方有效：例如在桌面上“小布识屏”不会打开，圈定即搜也就不会出现。如果较长时间没用过Google，第一次可能没有反应，再试一次即可

需要：

1. 在MiCTS设置中开启“长按触发圈定即搜”
2. 开启“长按主屏幕键触发圈定即搜”服务：设置 → 无障碍 → 已下载的应用。如果系统提示受限设置而无法开启，请在MiCTS的应用信息页面（⋮ 菜单）中允许受限设置，或通过adb开启该服务（见下文）
3. ColorOS按键导航：
   - 允许MiCTS自启动：设置 → 应用 → 自启动。否则MiCTS在后台时ColorOS不会通知它长按事件
   - 关闭“长按主屏幕键唤醒‘小布识屏’”（设置 → 系统导航方式），否则会和圈定即搜一起打开小布
4. ColorOS手势导航（设置 → 系统导航方式）：
   - 关闭“隐藏手势指示条”
   - 开启“长按手势指示条唤醒‘小布识屏’”

MiCTS设置中开关下方会显示还缺少什么，“修复”按钮会引导到下一步。

无障碍服务和“小布识屏”也可以在电脑上通过adb设置。自启动和手势指示条只能在ColorOS的设置中修改。以下命令适用于PowerShell以及Linux/macOS终端。

开启服务（已开启的其他无障碍服务会保留）：

```
adb shell 'c=com.parallelc.micts/com.parallelc.micts.HomeHoldService; v=$(settings get secure enabled_accessibility_services); case "$v" in *"$c"*) ;; ""|null) settings put secure enabled_accessibility_services "$c" ;; *) settings put secure enabled_accessibility_services "$v:$c" ;; esac; settings put secure accessibility_enabled 1'
```

按键导航：长按主屏幕键不再打开“小布识屏”：

```
adb shell settings put secure oplus_home_button_wake_up_ocr_enable 0
```

手势导航：长按手势指示条打开“小布识屏”，MiCTS会将其替换：

```
adb shell settings put secure oplus_home_handle_wake_up_ocr_enable 1
```

“长按触发圈定即搜”开关本身只能在MiCTS中开启

### 触发出来是Google助理，不是圈定即搜

Google不是最新版，更新一下

### 有时无法成功触发，手动打开Google后才会出现刚才圈定即搜的界面

原因应该是墓碑机制导致的，看看手机有没有相关的设置可以把Google加到白名单里，比如电池优化选择无限制等，在模块设置里`系统触发服务`使用`CSHelper`应该没有这个问题

### 圈定即搜中的“访问”按钮和链接打不开

在ColorOS上，默认浏览器为三星浏览器时会出现这种情况。Google会在浏览器标签页中打开网页链接，而三星浏览器从最近任务中被上滑清除后，ColorOS不允许Google启动它，链接便没有任何反应。允许浏览器自启动也无济于事。请将默认浏览器改为其他浏览器，例如Chrome或Vivaldi，或者不要上滑清除三星浏览器。如果浏览器已重新运行，请重新打开圈定即搜

## 贡献翻译

你可以通过[Crowdin](https://crowdin.com/project/micts)贡献翻译

如果你需要贡献一个新的语言，请先提交一个issue

## Star History

<a href="https://star-history.com/#parallelcc/micts&Date">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date&theme=dark" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date" />
   <img alt="Star History Chart" src="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date" />
 </picture>
</a>
