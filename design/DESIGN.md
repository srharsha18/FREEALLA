# FREEALLA Design System & Source of Truth

> **Design Reference**: [Stitch Preview 11283896874486101481](https://stitch.google.com/preview/11283896874486101481?node-id=4021ef69d9e4400ca285b94782ab542c)
> **Companion Files**: `/design/code.html`, `/design/screen.png`

---

## 1. Palette & Tokens

| Token | Hex Value | Role | Usage |
|---|---|---|---|
| `--color-canvas` | `#FAFAF7` | Ivory Background | Main page background, subtle luxury paper feel |
| `--color-primary` | `#8B1E2D` | Royal Burgundy | Brand header, hero accents, primary actions |
| `--color-accent` | `#C5A059` | Champagne Gold | Highlight tags, badges, decorative borders, active state |
| `--color-obsidian` | `#0A0A0A` | Deep Obsidian | Primary high-contrast text, dark mode canvas |
| `--color-border` | `#E5E0D8` | Hairline Border | 1px clean crisp division borders |
| `--color-seat-avail` | `#10B981` | Emerald Green | Available seats |
| `--color-seat-sel` | `#F97316` | Sunset Orange | Selected seats |
| `--color-seat-booked`| `#94A3B8` | Slate Grey | Booked / unavailable seats |

---

## 2. Typography

* **Heading Font**: `'Playfair Display', Georgia, serif`
  * Applied to: Hero titles, section headings, brand logotype, pricing highlights.
* **Body Font**: `'Raleway', system-ui, sans-serif`
  * Applied to: Body copy, bus details, booking forms, boarding pass details.
* **Label / Micro-copy Style**:
  * `text-transform: uppercase;`
  * `letter-spacing: 0.08em;`
  * `font-weight: 600;`

---

## 3. Strict Geometric Rules

* **0px Border Radius**: `border-radius: 0 !important;`
  * No rounded pill buttons, no bubbly cards.
  * Every card, button, input box, modal, and seat box must be strictly rectangular with razor-sharp edges.
* **Hairline Borders**: `1px solid #E5E0D8`
* **Clean Shadows**: Subtle or no drop-shadows, prioritizing architectural grid lines over soft blurs.

---

## 4. Brand Copy & Micro-Humor

* **Header Badge**: `"ಕನ್ನಡ ನಾಡಿನ ನಂ.1 ಬಸ್ ಬುಕಿಂಗ್ | FICTIONAL PARODY"`
* **Main Hero Title**: `"Free ride bekandre bere kade hogi guru!"`
* **Hero Subtitle**: `"Illi seat booking ide, payment compulsory ide! Premium buses connecting Bengaluru, Mysuru, Mangaluru, Hubballi & beyond."`
* **Footer Disclaimer**: `"FREEALLA is an educational parody mini-project created for CSE OOPS coursework. It has no connection with any government transport corporation or free travel schemes."`
