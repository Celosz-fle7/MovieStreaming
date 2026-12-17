# Database & Local Storage

| Data | Storage |
| --- | --- |
| Auth tokens | Encrypted SharedPreferences (`core/security`) |
| Theme/appearance | DataStore (`core/datastore`) |
| Player preferences | DataStore |
| Account/profile cache | Room (`core/database`) |
| Catalog cache | Room |
| Provider cache | Room |
| Watch history / continue watching | Room + backend |
| Downloads metadata | Room |
| Filter presets | Room + backend |
| Update information | DataStore + backend (`version.json`) |

Cache can be cleared without deleting account data or licensed downloads.
