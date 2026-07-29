# Screenshots

Screenshots are the first thing people look at when deciding whether to try a
project, so this folder is worth five minutes.

## How to capture them

1. Start the app with `run.bat`.
2. On each screen below, press **Win + Shift + S**, drag around the window, then
   paste into Paint and save as PNG here. (macOS: **Cmd + Shift + 4**, then
   press Space and click the window.)

Capture these five, with exactly these filenames:

| Filename | Screen |
|---|---|
| `signin.png` | The Sign in window |
| `home.png` | The Home screen with the category buttons |
| `post.png` | The Post form, with a photo loaded |
| `shop.png` | The Pet food page showing the product grid |
| `admin.png` | The admin panel listing users |

## How to show them in the main README

Once the files are here, replace the Screenshots section of the top-level
`README.md` with this:

```markdown
## Screenshots

| Sign in | Home |
|---|---|
| ![Sign in](docs/screenshots/signin.png) | ![Home](docs/screenshots/home.png) |

| Post a pet | Shop |
|---|---|
| ![Post](docs/screenshots/post.png) | ![Shop](docs/screenshots/shop.png) |

![Admin panel](docs/screenshots/admin.png)
```

Keep each image under about 300 KB so the repo stays small — resizing the window
to 800x500 before capturing is usually enough.
