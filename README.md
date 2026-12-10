# Fossify Contacts — iOS-style edition
<img alt="Logo" src="graphics/icon.webp" width="120" />

An unofficial redesign of [Fossify Contacts](https://github.com/FossifyOrg/Contacts) that looks and feels like the iOS
Contacts app, while keeping **Material You**: every color still comes from your theme or wallpaper. Only the shapes,
spacing, typography and icons follow iOS.

> [!NOTE]
> This is a personal fork. It is not affiliated with or endorsed by Fossify.
> For the original app, see the [Fossify Contacts repository](https://github.com/FossifyOrg/Contacts).

## Download

Get the latest APK from **[Releases](https://github.com/alifuaderkan/Contacts/releases/latest)**.

The APK is signed with this fork's own key but uses the same package name as Fossify Contacts, so it cannot be
installed over the official app: uninstall Fossify Contacts first. Your contacts are stored by Android, not by the app,
so they stay where they are.

## What's different

- **Main screen:** a large title that collapses into the navigation bar, an iOS search field with Cancel, + and ellipsis
  buttons instead of floating buttons, and a bottom tab bar with Contacts, Favorites, Groups and the Keypad.
- **Lists:** the sorted part of the name in bold, monogram avatars, inset hairlines, sticky letter sections and an
  accent-colored section index. Groups show their member count and a chevron.
- **Contact card:** a big round photo or monogram, the name and job, rounded message / call / mail / favorite buttons
  and the details in inset cards.
- **Edit screen:** a round photo and every kind of detail in its own card, with accent type labels, "add phone",
  "add email"… rows and a Save text button.
- **Settings:** grouped inset sections with gray headers, values on the right with a chevron and iOS-like switches.
- **Icons:** original iOS-style glyphs replace the Material icons in menus and contact details.

<div align="center">
<img alt="Contacts" src="graphics/ios-style/contacts.webp" width="30%">
<img alt="Contact card" src="graphics/ios-style/contact_card.webp" width="30%">
<img alt="Edit contact" src="graphics/ios-style/edit_contact.webp" width="30%">
<img alt="Contacts, dark" src="graphics/ios-style/contacts_dark.webp" width="30%">
<img alt="Contact card, dark" src="graphics/ios-style/contact_card_dark.webp" width="30%">
<img alt="Settings" src="graphics/ios-style/settings.webp" width="30%">
</div>

## Türkçe

Fossify Contacts'ın iOS Kişiler uygulamasına benzeyen, resmi olmayan bir sürümü. Material You korunuyor: bütün renkler
temadan ya da duvar kâğıdından geliyor; şekiller, boşluklar, yazılar ve ikonlar iOS'u takip ediyor.

- En son APK'yı **[Releases](https://github.com/alifuaderkan/Contacts/releases/latest)** sayfasından indirin.
- Resmi Fossify Contacts ile aynı paket adını ama farklı bir imzayı kullandığı için önce resmi uygulamayı kaldırın.
  Kişileriniz uygulamada değil Android'de saklandığı için silinmez.
- Yenilikler: büyük başlıklar ve alt sekme çubuğu, baş harfli yuvarlak avatarlar, kartlı kişi ekranı ve düzenleme
  ekranı, gruplu ayarlar ve iOS tarzı ikonlar.

## Building

```bash
./gradlew assembleFossRelease
```

Release builds are signed with `keystore.properties` or the `SIGNING_*` environment variables,
see [keystore.properties_sample](keystore.properties_sample).

Every push to the `claude/ponytail-hvgojg` branch is built and published under Releases by the
[iOS-style release](.github/workflows/ios-release.yml) workflow. It needs these repository secrets
(Settings → Secrets and variables → Actions): `SIGNING_KEYSTORE_BASE64` (the keystore, base64 encoded),
`SIGNING_STORE_PASSWORD`, `SIGNING_KEY_ALIAS` and `SIGNING_KEY_PASSWORD`.

## About Fossify Contacts

Fossify Contacts is a privacy-friendly, open-source contact manager without ads or unnecessary permissions.
Explore the other Fossify apps at https://www.fossify.org and their code at https://www.github.com/FossifyOrg.

## License

Fossify Contacts is licensed under the [GNU General Public License v3.0](LICENSE), and so is this fork.
