# SEO and store discovery

**SEO is mandatory.** Screens, picture names, the store listing and the website must follow this document, and the checklists below are part of the release.

People can find the app in two places, and each has its own rules:

| Place | Name | What is ranked |
|---|---|---|
| Google Play search | ASO (app store optimization) | Store listing, ratings, app quality |
| Google Search | SEO | The Google Play page and the project website |

Text inside an Android screen is not indexed by Google Search. The app helps discovery through quality, ratings, picture names reused on the website, and links that open the app.

## Status
| Item | Status | Phase |
|---|---|---|
| App translated into many languages | Done, see [I18N.md](I18N.md) | 1 |
| App name | Decided: Puzzle | 1 |
| Store listing | Not written | 6 |
| Website | Not built | 6 |
| App links | Not implemented | After the website exists |

## 1. App name
The owner decided on 2 January 2027 to keep the name **Puzzle**.

| Place | Name |
|---|---|
| Launcher and app | Puzzle |
| Google Play listing | `Puzzle: Jigsaw Puzzles` (22 characters, proposal) |

Many apps use the word "Puzzle", so the name alone will not bring this app to the top of the search results. To compensate:
- The Google Play name adds "Jigsaw", which describes the game and has fewer unrelated results.
- The icon, screenshots and ratings have to set the app apart.
- Keywords in the descriptions cover more specific searches, such as playing offline.

The name can still be changed after the release, unlike the `applicationId`. Review it when preparing phase 6, and check the exact listing name for conflicts with existing apps and trademarks. Do not use "Jigidi" or the name of another game.

## 2. Google Play listing
| Field | Limit | How to write it |
|---|---|---|
| App name | 30 characters | App name first, then the main keyword |
| Short description | 80 characters | The main benefit in one sentence, with the main keyword |
| Full description | 4000 characters | The most important points in the first 2-3 lines, then short sections |
| Icon, feature graphic, screenshots | See [ICONS.md](ICONS.md) | The first 2-3 screenshots show real gameplay |

### Keywords
1. List the words players would type: *jigsaw puzzle*, *jigsaw puzzles offline*, *puzzle games for adults*, *photo puzzle*.
2. Check them with Google Play search suggestions, competing listings and Google Trends.
3. Choose 1 main keyword and 5-8 related ones **for each language**.
4. Use them in natural sentences. Never repeat them or list them one after another.

Record the chosen keywords here:

| Language | Main keyword | Related keywords | Checked on |
|---|---|---|---|
| English | jigsaw puzzles (proposal) | offline, relaxing, photo puzzle, for adults | Not checked |

### Draft in English
Use only features that the released version really has.

- **Short description:** `Relaxing jigsaw puzzles with 24 to 300 pieces. Play offline, no account needed.`
- **Opening lines:** Choose a picture, pick the number of pieces and relax. Your progress is saved automatically, even without an internet connection.

### Not allowed
Google Play can reject or remove a listing for these:
- Claims about ranking, price or awards in the name, icon or developer name: "best", "#1", "free", "top".
- Emoji, repeated symbols, or words in capitals that are not part of the brand.
- Repeated or unrelated keywords, names of other apps, or quotes from users.
- Screenshots of features that do not exist.

### Listing languages
- Translate the name, both descriptions and the text in screenshots. Keywords need research in each language, not a literal translation.
- Start with English and the languages where the closed test shows interest. A poor machine translation is worse than the English listing.

### Ratings and quality
Crashes and freezes reduce visibility on Google Play, so the targets in [PERFORMANCE.md](PERFORMANCE.md) are also discovery targets.

- Ask for a rating with the Google Play In-App Review API after a completed puzzle. Never ask during a game, on the first day, or in exchange for a reward.
- Reply to reviews, especially those that report bugs.

## 3. In-app rules
- **Picture names** describe what is visible, in natural words: "Red boat on a mountain lake", not "IMG_2041" or "Picture 12". The same names are used for thumbnails, image descriptions and website pages.
- **Categories** use words that people search for: nature, animals, cities, food.
- Every picture has a stable ID that never changes, for example `nature-mountain-lake-01`. Future links depend on it.
- Images have a `contentDescription`. This is required for accessibility, see [UI.md](UI.md).
- **Sharing** (feature C6) includes the picture name and a link to the app.

## 4. Website
The website also hosts the privacy policy and `app-ads.txt`, which AdMob uses to verify the app. Both need the same domain as the developer website in the Google Play listing.

| Page | Purpose |
|---|---|
| `/` | Presents the game, with screenshots and a Google Play link |
| `/privacy` | Privacy policy |
| `/app-ads.txt` | AdMob verification, at the root of the domain |
| `/puzzles/<category>` | Pictures by category. Add these only with useful original content |

### Requirements for every page
- One `<title>` of about 50-60 characters, unique for the page, with the main keyword first.
- One `<meta name="description">` of about 150 characters, unique for the page.
- One `<h1>`, and headings in the correct order.
- Short, readable, permanent URLs in lower case with hyphens.
- A `canonical` link, HTTPS, and no broken links.
- Content is present in the HTML and does not depend on JavaScript.
- Images have descriptive file names, `alt` text, width and height, and use WebP or AVIF.
- Open Graph title, description and image (1200x630 px) for sharing.
- `SoftwareApplication` structured data on the home page. Include ratings only if they are real and visible on the page.

### Requirements for the whole site
- `sitemap.xml` and `robots.txt`, submitted in Google Search Console.
- One URL per language (`/en/`, `/vi/`), linked with `hreflang` including `x-default`. Do not redirect visitors automatically by location.
- Works on phones first.
- Core Web Vitals for at least 75% of visits:

| Metric | Target |
|---|---|
| LCP (main content visible) | 2.5 seconds or less |
| INP (response to input) | 200 ms or less |
| CLS (layout movement) | 0.1 or less |

### Not allowed
Bought links, hidden text, copied text, and many near-identical pages made only for search engines.

## 5. Links that open the app
After the website exists, use Android App Links so that a puzzle page opens in the installed app:
- Publish `/.well-known/assetlinks.json` with the release signing certificate fingerprint.
- Use the same URL on the website and in the app: `/puzzles/nature/mountain-lake-01`.
- Without the app, the link shows a useful page with a Google Play link.

## 6. Measuring
| Tool | What to follow |
|---|---|
| Play Console > Store performance | Visits, installs, search terms, conversion by country |
| Play Console > Store listing experiments | Compare icons, screenshots and descriptions |
| Play Console > Android vitals | Crashes, freezes |
| Google Search Console | Search terms, clicks, indexing problems |
| PageSpeed Insights | Core Web Vitals |

Review once a month after the release. Change one thing at a time, and record the date and the result.

## Checklists
**Every pull request that adds pictures or screens**
- [ ] Descriptive picture and category names with stable IDs
- [ ] `contentDescription` for images

**Before publishing the store listing**
- [ ] Listing name within 30 characters, checked for conflicts
- [ ] Keywords researched for each listing language
- [ ] Descriptions within the limits and true for this version
- [ ] Icon, feature graphic and screenshots ready
- [ ] Website, privacy policy and `app-ads.txt` online

**Before publishing a website page**
- [ ] Title, description, `h1`, canonical and `hreflang` set
- [ ] Structured data passes the Rich Results Test
- [ ] Core Web Vitals within the targets on a phone
- [ ] Added to the sitemap

## Official references
- [Google Play metadata policy](https://support.google.com/googleplay/android-developer/answer/9898842?hl=en)
- [Get discovered on Google Play search](https://support.google.com/googleplay/android-developer/answer/4448378?hl=en)
- [Create and set up your app](https://support.google.com/googleplay/android-developer/answer/9859152?hl=en)
- [Google Search SEO starter guide](https://developers.google.com/search/docs/fundamentals/seo-starter-guide)
- [Localized versions of pages](https://developers.google.com/search/docs/specialty/international/localized-versions)
- [Software app structured data](https://developers.google.com/search/docs/appearance/structured-data/software-app)
- [Web Vitals](https://web.dev/articles/vitals)
- [app-ads.txt for AdMob](https://support.google.com/admob/answer/9363762?hl=en)
- [Android App Links](https://developer.android.com/training/app-links)
