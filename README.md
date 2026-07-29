# PetFinder

A desktop pet adoption and pet-supplies application built with Java Swing.
Sign up, browse pets by category, post a pet of your own for adoption, shop for
food, toys and grooming products, and look up vets. Administrators get a
separate login with a panel for managing user accounts.

Built as the final project for Object Oriented Programming 1 (OOP1).

---

## Run it in 30 seconds

You need a **JDK 11 or newer** on your PATH ([get one here](https://adoptium.net)).
Nothing else — no database to install.

**Windows**

```
setup.bat     ..... once, downloads the 2.5 MB database driver
run.bat       ..... compiles and starts the app
```

**Linux / macOS**

```
chmod +x setup.sh run.sh
./setup.sh
./run.sh
```

That's it. On first launch the app creates its own database file
(`petfinder.mv.db`) in the project folder and fills in the tables, so you can
sign up and start clicking immediately.

> If `h2.jar` is already in the repo, you can skip `setup.bat` entirely and go
> straight to `run.bat`.

**Admin login:** `admin` / `changeme`

---

## Screenshots

Screenshots live in `docs/screenshots/`. See the note in that folder for which
screens to capture and how to link them here.

---

## Using Oracle instead

The project was originally built against Oracle XE, and that still works — the
embedded database is just the default so newcomers aren't blocked.

1. Make sure Oracle XE is running.
2. `copy db.properties.example db.properties` (or `cp` on Linux/macOS).
3. Uncomment the Oracle lines in `db.properties` and fill in your password.
4. `run.bat`.

The app creates its tables on Oracle too. If your account isn't allowed to
create tables, have a DBA run `schema.sql` first.

`db.properties` is gitignored, so your password never reaches GitHub.

---

## Screens

| Screen | What it does |
|---|---|
| Sign in / Sign up | Account creation and login, backed by the `user_info` table |
| Admin login | Separate login backed by the `admin` table |
| Home | Category browser for cats, dogs, rabbits, goldfish and birds |
| Post | Upload a photo and details to list a pet for adoption |
| Pet food / Pet toys / Grooming | Product pages with a running basket total |
| Vet | Contact details for veterinary clinics |
| Payment | Checkout screen |
| Admin panel | View, edit and delete registered users |
| About us | Project credits |

---

## Troubleshooting

| What you see | What it means |
|---|---|
| `javac was not found` | You have a JRE, not a JDK. Install a JDK from [adoptium.net](https://adoptium.net). |
| `No database driver found in this folder` | Run `setup.bat` (or `setup.sh`) first. |
| `No suitable driver found for jdbc:...` | You started the app with `java Start`. Use `run.bat` / `run.sh` — they put the driver jars on the classpath. |
| Screens are blank, no pictures | You launched from the wrong folder. The app loads images with relative paths, so run it from the project root. |
| `Could not reach the database at ...` | Your `db.properties` points at an Oracle server that isn't running. Delete `db.properties` to fall back to the built-in database. |
| `The database rejected the username or password` | Wrong credentials in `db.properties`. |
| Add / Remove buttons do nothing | The `product_sales` table has no rows. Delete `petfinder.mv.db` and restart to have it rebuilt, or run `schema.sql` on Oracle. |
| Bird page says "No photo posted yet" | Expected — nobody has posted a bird yet. Post one from the Post page. |

Still stuck? Open an issue with the exact message from the dialog.

---

## Project layout

```
Start.java               Entry point - opens the Sign in window
setup.bat / setup.sh     Downloads the H2 driver (run once)
compile.bat              Compiles with the drivers on the classpath
run.bat / run.sh         Compiles if needed, then starts the app
Class/                   Non-UI classes
  Conn.java              Database configuration and connection factory
  Schema.java            Creates the tables on first run
  User.java              User model, plus the file-based account fallback
  PostClass.java         Writes a pet listing to its category text file
Frame/                   One class per Swing window
  NavBar.java            The shared top bar used by every screen
  ShopPage.java          Shared shop screen: product grid, basket, checkout
  Signin, Page1          Sign in and sign up
  Admin, UserData        Admin login and the user management panel
  Home, Post, About      Main navigation, the post form, credits
  Catpost, Dogpost, …    Per-category listing pages
  Food, Toys, Grooming   ShopPage subclasses - each just declares six products
  Vet                    Vet directory
  Payment, PaymentProcess, Mobile
                         Checkout flow
Image/                   Application artwork and icons
PostImage/               Photos uploaded through the Post page at runtime
*.txt                    Most recent pet listing per category
schema.sql               Reference DDL (the app normally creates tables itself)
```

### Two classes worth knowing about

**`NavBar`** builds the purple bar at the top of every screen and owns all the
navigation logic. A screen adds it in one line:

```java
this.add(new NavBar(this, NavBar.HOME, NavBar.ABOUT));
```

**`ShopPage`** contains the whole shop screen — the six-product grid, the
quantity buttons, the running total and the database access. `Food`, `Toys` and
`Grooming` are ~20 lines each and do nothing but list their products:

```java
public class Food extends ShopPage
{
    public Food()
    {
        super(new Product[]
        {
            new Product(1, "Cat Food", 800, "Image/cattfood.png"),
            …
        });
    }
}
```

One caveat if you edit the screens: each frame keeps the `JFrame` default
`BorderLayout`, so the **last** component added takes the CENTER slot and is
stretched to fill the window, while earlier ones keep their `setBounds()` and
paint on top. The nav bar must therefore be added *before* the body panel.

---

## Known limitations

Honest gaps rather than bugs, worth knowing before building on this:

- **Passwords are stored and compared in plaintext.** A real deployment would
  hash them (bcrypt or PBKDF2). Fine for coursework, don't reuse as-is.
- **Each category keeps only one listing.** `PostClass.addPet()` overwrites the
  category's text file, so posting a new cat replaces the previous one.
- **The shop basket is global.** `product_sales` isn't tied to a user, so all
  users share one basket.
- **The five category pages are still near-duplicates** of each other and could
  collapse into one parameterised class, the way the shop pages did.
- **Windows use absolute pixel coordinates** (`setLayout(null)`), so the UI
  doesn't resize gracefully.

---

## Credits

Abrar Faiaz Siddiquy (23-51842-2) and Syeda Faiza Nawar (23-53850-3),
OOP1 Section P, under the supervision of Syed Nafiul Shefat.

## Licence

MIT — see [LICENSE](LICENSE). The bundled `ojdbc8.jar` (Oracle) and `h2.jar`
(H2 Database Engine) remain under their own licences.
