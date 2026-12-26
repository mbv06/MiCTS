# MiCTS



[![Звёзды](https://img.shields.io/github/stars/parallelcc/MiCTS?label=%D0%97%D0%B2%D1%91%D0%B7%D0%B4%D1%8B)](https://github.com/parallelcc/MiCTS) [![Скачивания](https://img.shields.io/github/downloads/mbv06/MiCTS/total?label=%D0%A1%D0%BA%D0%B0%D1%87%D0%B8%D0%B2%D0%B0%D0%BD%D0%B8%D1%8F)](https://github.com/mbv06/MiCTS/releases) [![Релиз](https://img.shields.io/github/v/release/mbv06/MiCTS?label=%D0%A0%D0%B5%D0%BB%D0%B8%D0%B7)](https://github.com/mbv06/MiCTS/releases/latest)  [![DeepWiki](https://img.shields.io/badge/DeepWiki-parallelcc%2FMiCTS-blue.svg?logo=data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACwAAAAyCAYAAAAnWDnqAAAAAXNSR0IArs4c6QAAA05JREFUaEPtmUtyEzEQhtWTQyQLHNak2AB7ZnyXZMEjXMGeK/AIi+QuHrMnbChYY7MIh8g01fJoopFb0uhhEqqcbWTp06/uv1saEDv4O3n3dV60RfP947Mm9/SQc0ICFQgzfc4CYZoTPAswgSJCCUJUnAAoRHOAUOcATwbmVLWdGoH//PB8mnKqScAhsD0kYP3j/Yt5LPQe2KvcXmGvRHcDnpxfL2zOYJ1mFwrryWTz0advv1Ut4CJgf5uhDuDj5eUcAUoahrdY/56ebRWeraTjMt/00Sh3UDtjgHtQNHwcRGOC98BJEAEymycmYcWwOprTgcB6VZ5JK5TAJ+fXGLBm3FDAmn6oPPjR4rKCAoJCal2eAiQp2x0vxTPB3ALO2CRkwmDy5WohzBDwSEFKRwPbknEggCPB/imwrycgxX2NzoMCHhPkDwqYMr9tRcP5qNrMZHkVnOjRMWwLCcr8ohBVb1OMjxLwGCvjTikrsBOiA6fNyCrm8V1rP93iVPpwaE+gO0SsWmPiXB+jikdf6SizrT5qKasx5j8ABbHpFTx+vFXp9EnYQmLx02h1QTTrl6eDqxLnGjporxl3NL3agEvXdT0WmEost648sQOYAeJS9Q7bfUVoMGnjo4AZdUMQku50McDcMWcBPvr0SzbTAFDfvJqwLzgxwATnCgnp4wDl6Aa+Ax283gghmj+vj7feE2KBBRMW3FzOpLOADl0Isb5587h/U4gGvkt5v60Z1VLG8BhYjbzRwyQZemwAd6cCR5/XFWLYZRIMpX39AR0tjaGGiGzLVyhse5C9RKC6ai42ppWPKiBagOvaYk8lO7DajerabOZP46Lby5wKjw1HCRx7p9sVMOWGzb/vA1hwiWc6jm3MvQDTogQkiqIhJV0nBQBTU+3okKCFDy9WwferkHjtxib7t3xIUQtHxnIwtx4mpg26/HfwVNVDb4oI9RHmx5WGelRVlrtiw43zboCLaxv46AZeB3IlTkwouebTr1y2NjSpHz68WNFjHvupy3q8TFn3Hos2IAk4Ju5dCo8B3wP7VPr/FGaKiG+T+v+TQqIrOqMTL1VdWV1DdmcbO8KXBz6esmYWYKPwDL5b5FA1a0hwapHiom0r/cKaoqr+27/XcrS5UwSMbQAAAABJRU5ErkJggg==)](https://deepwiki.com/parallelcc/MiCTS)



[简体中文](/README_zh.md)&nbsp;&nbsp;|&nbsp;&nbsp;[English](/README.md)&nbsp;&nbsp;|&nbsp;&nbsp;Русский&nbsp;&nbsp;|&nbsp;&nbsp;[Türkçe](/README_tr.md)&nbsp;&nbsp;|&nbsp;&nbsp;[فارسی](/README_fa.md)



Триггер для Circle to Search на любом устройстве Android 9–16



*Это приложение предназначено только для запуска Circle to Search и не может решать проблемы, которые могут возникнуть после запуска*



## Об этом форке

Это форк [parallelcc/MiCTS](https://github.com/parallelcc/MiCTS). С ним MiCTS надёжно работает **без root** на телефонах, где оригинал только пишет «Триггер не сработал!». Разрабатывается и проверяется на OnePlus с китайской ColorOS (Android 17).

Что добавлено к оригиналу:

- **Восстановление сервиса ассистента.** Китайская ColorOS может оставить сервис ассистента Google ненастроенным, и тогда ничего не запускается. MiCTS сам настраивает его заново. Для этого нужно разрешение, которое выдаётся через adb: [как его выдать](#пишет-сервис-ассистента-не-настроен)

- **Показывает, что не так, и помогает исправить.** В настройках есть строка статуса, а кнопка «Исправить» ведёт на нужный системный экран. Первый запуск делает то же самое, если Google ещё не выбран ассистентом

- **Запуск удержанием «Домой» без root.** На ColorOS с навигацией кнопками работает надёжно, с жестами — экспериментально: [как настроить](#circle-to-search-по-удержанию-домой-без-root)

- **В кадр попадает нужный экран.** Плитка ждёт, пока закроется шторка, а запуск с задержкой больше не захватывает чёрный экран

- **Работает и после сворачивания Circle to Search.** Google может оставить старую сессию открытой и не реагировать на новые запуски, поэтому MiCTS сначала закрывает её

Функции для LSPosed (root) такие же, как в оригинале.

Скачать: [последний релиз](https://github.com/mbv06/MiCTS/releases/latest). Он подписан другим ключом, поэтому сначала удалите оригинальный MiCTS.



## Как использовать



1. Установите последнюю версию [Google](https://play.google.com/store/apps/details?id=com.google.android.googlequicksearchbox), включите автозапуск, выключите ограничения на работу в фоновом режиме, и установите Google ассистентом по умолчанию




2. Установите и запустите MiCTS

   - Если вам повезет, то Circle to Search будет запускаться без root при запуске MiCTS

   - Если ничего не произошло, скорее всего, Google отключил функцию Circle to Search для вашего устройства (вы можете убедиться в этом, проверив сообщение `Omni invocation failed: not enabled` в Logcat). Попробуйте выполнить следующие действия **с root**:

     - Активируйте модуль в LSPosed, включите `Подмену устройства для Google` в [настройках MiCTS](#как-открыть-настройки) и принудительно перезапустите Google

     - Если он все еще не работает, измените `com.google.android.apps.search.omnient.device` флаг `45631784` на true, используя [GMS-Flags](https://github.com/polodarb/GMS-Flags).





3. Настройка метода триггера

   - Триггер срабатывает при запуске MiCTS, поэтому вы можете использовать другие приложения, такие как Quick Ball, Xposed Edge, ShortX и т. д., установите запуск MiCTS в качестве действия, чтобы настроить метод срабатывания

   - MiCTS предоставляет кнопку в шторке в качестве триггера, поэтому вы можете добавить ее в шторку и запускать триггеры, нажимая на неё

   - Без root MiCTS может запускать Circle to Search удержанием «Домой»: в навигации кнопками это работает штатно, в навигации жестами на ColorOS — экспериментально, через «Быстрый поиск Breeno». Подробнее: [Circle to Search по удержанию «Домой» без root](#circle-to-search-по-удержанию-домой-без-root)

   - Для устройств Xiaomi в MiCTS встроена поддержка `Триггера по зажатию полосы управления с помощью жестов` и `Триггера по зажатию кнопки домой`, которые можно включить в настройках MiCTS (необходимо активировать модуль и перезагрузить телефон после установки MiCTS)

   - Для устройств Samsung с Android 13 и выше можно загрузить и установить "Routines+" из [Galaxy Store](https://galaxystore.samsung.com/detail/com.samsung.android.app.routineplus) или [Good Lock](https://galaxystore.samsung.com/detail/com.samsung.android.goodlock). Затем перейдите в раздел "Настройки" > "Режимы и рутина", чтобы создать конфигурации, запускающие MiCTS по действию, например долгому нажати кнопки питания

   



## Настройки



### Как открыть Настройки

- Зажмите значок приложения MiCTS, отобразится опция "Настройки"

- На странице Модули в LSPosed выберите MiCTS, затем нажмите на значок настроек

- Зажмите кнопку в шторке



### Настройки Приложения

- Статус: Настроен ли системой сервис ассистента, есть ли у MiCTS разрешение настроить его самому и разрешён ли ассистенту доступ к экрану (без него Google отказывает в Circle to Search). Пояснения по кнопке «i», оттуда же кнопка «Настройки ассистента» открывает выбор ассистента и доступ к экрану. Если сервис не настроен, а разрешение есть, появится кнопка «Исправить»

- Circle to Search по удержанию: Запуск Circle to Search удержанием «Домой» (в навигации жестами — удержанием панели подсказок), по умолчанию выключен. Под переключателем — пояснение для текущего режима навигации и проверки: служба спец. возможностей, автозапуск, панель подсказок и Breeno. Кнопка «Исправить» сама переключает Breeno (если выдано разрешение WRITE_SECURE_SETTINGS) или открывает нужный экран настроек. Подробнее: [Circle to Search по удержанию «Домой» без root](#circle-to-search-по-удержанию-домой-без-root)

- Задержка обычного триггера: Задержка при срабатывании при запуске MiCTS. Лучше оставить 0 мс (по умолчанию): Circle to Search срабатывает раньше, чем лаунчер начнёт анимацию открытия. С небольшой задержкой эта анимация может попасть в кадр

- Задержка триггера кнопки в шторке: Задержка триггера при нажатии кнопки в шторке. Отсчитывается от момента, когда шторка закрылась, поэтому обычно хватает 0 мс (по умолчанию). Увеличьте, только если шторка всё же попадает в кадр

- Асинхронный триггер: Можно не включать. Запуск из шторки и запуск с задержкой и так не блокируют экран, а при 0 мс разницы нет



### Настройки Модуля

Необходимо активировать модуль в LSPosed

- Сервис системных триггеров: Системная служба, используемая при срабатывании триггера. Будут показаны только поддерживаемые службы. Необходимо добавить Системный Framework в область действия в LSPosed

   - VIS: Поддерживается на Android 9-16. Необходимо установить Google как ассистент по умолчанию. Если модуль не активирован, будет использоваться только этот сервис

   - CSHelper: Поддерживает Android 14 QPR3 и выше. Не нужно устанавливать Google как ассистент по умолчанию

   - CSService: Поддерживает Android 15 и выше. Специальный сервис для Circle To Search, действие которого аналогично CSHelper





- Триггер по зажатию полосы управления с помощью жестов: Поддерживается только на устройствах Xiaomi. Необходимо добавить Системный Launcher/POCO Launcher в область действия в LSPosed





- Триггер по зажатию кнопки домой: Поддерживается только на устройствах Xiaomi. Необходимо добавить Системный Framework в область видимости в LSPosed





- Подмена устройства для Google: Необходимо добавить Google в область действия в LSPosed

   - Производитель: Модифицировать значение `ro.product.manufacturer` которое читает Google

   - Бренд: Модифицировать значение `ro.product.brand` которое читает Google

   - Модель: Модифицировать значение `ro.product.model` которое читает Google
     
   - Устройство: Модифицировать значение `ro.product.device` которое читает Google



## Частозадаваемые вопросы



### Пишет "Триггер не сработал!"



Скорее всего, Google не установлен как ассистент по умолчанию

### Пишет "Сервис ассистента не настроен"

Google выбран ассистентом, но система не подключила его сервис. Так бывает, например, на ColorOS CN после перезагрузки. MiCTS может сам вернуть сервис, если ему один раз выдать разрешение через adb:

```
adb shell pm grant com.parallelc.micts android.permission.WRITE_SECURE_SETTINGS
```

На ColorOS CN эта команда отклоняется. Тогда выполните эту команду два раза подряд: при первой установке `-g` это разрешение не выдаёт, только при обновлении:

```
adb install -r -g MiCTS.apk
```

При обновлении MiCTS до новой версии ColorOS CN сбрасывает это разрешение, поэтому ставьте обновления той же командой `adb install -r -g MiCTS.apk` (один раз, приложение уже установлено)

Состояние видно в настройках MiCTS в строке «Статус»

### Circle to Search по удержанию «Домой» без root

На ColorOS удержание «Домой» не вызывает ассистента по умолчанию, поэтому MiCTS замечает его сам через свою службу специальных возможностей. Служба ничего не читает с экрана.

- **Навигация кнопками** — работает штатно: удержание «Домой» сразу открывает Circle to Search, короткое нажатие по-прежнему ведёт на главный экран
- **Навигация жестами** — экспериментально, может работать нестабильно. Удержание панели подсказок по жестам ColorOS отдаёт только «Быстрому поиску Breeno», поэтому MiCTS дожидается его, закрывает и открывает Circle to Search: сначала видна анимация Breeno, Circle to Search появляется через несколько секунд. Работает только там, где открывается Breeno: например, на главном экране Breeno не запускается, а значит и Circle to Search тоже. Если Google долго не использовался, первый вызов может ничего не показать — повторите

Что нужно:

1. В настройках MiCTS включите «Circle to Search по удержанию»
2. Включите службу «Удержание «Домой» для Circle to Search»: Настройки → Специальные возможности → Скачанные приложения. Если Android не даёт её включить и пишет про ограниченные настройки, разрешите их на странице «О приложении» MiCTS (меню ⋮) или включите службу через adb (ниже)
3. Навигация кнопками на ColorOS:
   - разрешите MiCTS автозапуск: Настройки → Приложения → Автозапуск. Без него ColorOS не сообщает MiCTS об удержании, пока тот в фоне
   - выключите «Нажмите и удерживайте кнопку "Главный экран", чтобы использовать "Быстрый поиск Breeno"» (Настройки → Навигация в системе), иначе вместе с Circle to Search откроется Breeno
4. Навигация жестами на ColorOS (Настройки → Навигация в системе):
   - выключите «Скрыть панель с подсказками по использованию жестов»
   - включите «Нажмите и удерживайте панель подсказок по жестам, чтобы использовать "Быстрый поиск Breeno"»

Что из этого готово, видно в настройках MiCTS под переключателем, а кнопка «Исправить» ведёт к следующему шагу.

Службу и Breeno можно настроить с компьютера через adb. Автозапуск и панель подсказок ColorOS меняет только в своих настройках. Команды подходят для PowerShell и терминала Linux/macOS.

Включить службу (уже включённые службы спец. возможностей сохраняются):

```
adb shell 'c=com.parallelc.micts/com.parallelc.micts.HomeHoldService; v=$(settings get secure enabled_accessibility_services); case "$v" in *"$c"*) ;; ""|null) settings put secure enabled_accessibility_services "$c" ;; *) settings put secure enabled_accessibility_services "$v:$c" ;; esac; settings put secure accessibility_enabled 1'
```

Навигация кнопками — удержание «Домой» больше не открывает Breeno:

```
adb shell settings put secure oplus_home_button_wake_up_ocr_enable 0
```

Навигация жестами — удержание панели подсказок открывает Breeno, которого MiCTS подменит:

```
adb shell settings put secure oplus_home_handle_wake_up_ocr_enable 1
```

Сам переключатель «Circle to Search по удержанию» включается только в MiCTS.


### Вместо Circle to Search открывается Google ассистент



Убедитесь что Google обновлён до последней версии



### Иногда триггер не срабатывает успешно, и интерфейс появляется только после открытия Google



Скорее всего, это связано с механизмом закрытия фоновых процессов. Проверьте, есть ли на вашем устройстве соответствующие настройки и добавьте Google в белый список, например, выберите "Без ограничений" в экономии заряда батареи.



Эта проблема не должна возникать когда `Сервис системных триггеров` установлен в настройках модуля `CSHelper`

### «Перейти» и ссылки в Circle to Search ничего не открывают

Так бывает на ColorOS, когда браузер по умолчанию — Samsung Internet. Ссылки на сайты Google открывает во вкладке браузера, а после того как Samsung Internet смахнули из недавних приложений, ColorOS не даёт Google его запустить, и ссылка молча не открывается. Автозапуск для браузера не помогает. Выберите другой браузер по умолчанию, например Chrome или Vivaldi, или не смахивайте Samsung Internet. Если браузер уже снова запущен, откройте Circle to Search заново

## Участие в переводе
Вы можете помочь с переводом через [Crowdin](https://crowdin.com/project/micts)

Если вы хотите добавить новый язык, сначала создайте issue

## История звёзд



<a href="https://star-history.com/#parallelcc/micts&Date">

 <picture>

   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date&theme=dark" />

   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date" />

   <img alt="Star History Chart" src="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date" />

 </picture>

</a>
