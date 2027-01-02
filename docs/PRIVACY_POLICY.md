# Privacy policy

> **Status: draft, not published.** It describes version 1.0, including ads and crash reports that are not built yet. Complete the steps in [Before publishing](#before-publishing) first. This draft is not legal advice.

The text between the two lines is the policy itself.

---

## Privacy Policy for Puzzle

**Effective date:** [DATE]

This policy explains what information the Puzzle app for Android ("the app") uses, and why. The app is provided by [DEVELOPER NAME] ("we").

### In short
- You do not need an account, and we do not ask for your name, email address or phone number.
- Your photos and your games stay on your device.
- The app shows ads from Google. Google uses some device information for this.
- The app is not intended for children under 13.

### Information that stays on your device
- **Photos you choose.** If you create a puzzle from your own photo, the app only receives the photos you select. They are used to create the puzzle and are never sent to us.
- **Game progress and settings.** These are stored on your device. If backup is turned on in your Android settings, Google may include them in the backup of your Google account. We cannot access that backup.

### Information processed by Google for ads
The app uses Google AdMob to show ads. AdMob may collect and use:
- your IP address, which can be used to estimate your general location;
- device identifiers such as the advertising ID;
- how you interact with the app and with ads;
- diagnostic information, such as app start time and freezes.

Google uses this information to show and measure ads and to prevent fraud. Depending on your choices, ads may be personalised. Read more in [How Google uses information from sites or apps that use our services](https://policies.google.com/technologies/partner-sites) and in the [Google Privacy Policy](https://policies.google.com/privacy).

### Crash reports
If the app stops working, it sends a report to [CRASH REPORT PROVIDER]. The report contains technical details: device model, Android version, app version, an installation identifier, and the state of the app at the time of the crash. It does not contain your photos. We use the reports only to find and fix errors.

### Your choices
- **Ad consent.** Where the law requires it, the app asks for your consent before showing personalised ads. You can change your choice at any time in the app under Settings > Privacy.
- **Advertising ID.** You can reset or delete it in the privacy settings of your Android device.
- **Delete your data.** Delete the app or clear its storage in the Android settings to remove your games, settings and puzzle pictures from the device. Backups can be managed in your Google account.

### Sharing
We do not sell your personal information for money. We share information only with the providers named in this policy, for the purposes described, or when the law requires it. Some laws may treat the use of information for personalised ads as "sharing" or "selling". You can refuse personalised ads as described above.

### Storage and transfers
We do not operate a server that stores your information. Google and [CRASH REPORT PROVIDER] may process information in other countries and keep it for the periods described in their own policies.

### Children
The app is not directed at children under 13, and we do not knowingly collect their personal information. If you believe that a child has provided information, please contact us.

### Your rights
Depending on where you live, you may have the right to access, correct or delete your personal information, to object to its use, to withdraw your consent, or to complain to a data protection authority. Contact us to use these rights. We may not be able to identify you, because we do not store information that names you.

### Changes
We may update this policy when the app or the law changes. We will publish the new version on this page with a new effective date, and tell you in the app about important changes.

### Contact
[CONTACT EMAIL]

---

## Before publishing
Google Play requires a public web page with this policy and a link to it inside the app.

- [ ] Replace every placeholder:

| Placeholder | Needed from the owner |
|---|---|
| `[DEVELOPER NAME]` | The name shown on Google Play |
| `[CONTACT EMAIL]` | A public address. Create a separate one instead of using a personal address |
| `[CRASH REPORT PROVIDER]` | Decided with feature P9. Link to its privacy policy |
| `[DATE]` | The day the policy is published |

- [ ] Check every statement against the released version. Remove what does not exist, and add every new SDK.
- [ ] Settings > Privacy contains the consent choice and a link to the policy.
- [ ] The policy is online at `/privacy` on the website, see [SEO.md](SEO.md).
- [ ] An English and a Vietnamese version are published, see [I18N.md](I18N.md).
- [ ] The Data safety form in Play Console matches the policy.
- [ ] Someone with legal knowledge has reviewed the text, especially for the European Union, the United Kingdom, the United States and Vietnam.

## Data safety form
Starting point for the form in Play Console. Check it against [Google's AdMob disclosure](https://developers.google.com/admob/android/privacy/play-data-disclosure) when filling it in.

| Data type | Collected by | Purpose | Leaves the device |
|---|---|---|---|
| Approximate location, from the IP address | AdMob | Ads, analytics, fraud prevention | Yes |
| Device or other IDs | AdMob, crash reports | Ads, analytics, fraud prevention | Yes |
| App interactions | AdMob | Ads, analytics, fraud prevention | Yes |
| Crash logs and diagnostics | AdMob, crash reports | Analytics, app stability | Yes |
| Photos | - | Creating a puzzle | No |
| Game progress | - | Continuing a game | Only in the user's own Android backup |

## Today
The current version contains no ads, crash reports or analytics, requests no permissions, and sends no data.
