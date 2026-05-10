---
name: Grama-Angana
colors:
  surface: '#f9f9f9'
  surface-dim: '#dadada'
  surface-bright: '#f9f9f9'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f3f3f3'
  surface-container: '#eeeeee'
  surface-container-high: '#e8e8e8'
  surface-container-highest: '#e2e2e2'
  on-surface: '#1a1c1c'
  on-surface-variant: '#41493e'
  inverse-surface: '#2f3131'
  inverse-on-surface: '#f1f1f1'
  outline: '#717a6d'
  outline-variant: '#c0c9bb'
  surface-tint: '#2a6b2c'
  primary: '#00450d'
  on-primary: '#ffffff'
  primary-container: '#1b5e20'
  on-primary-container: '#90d689'
  inverse-primary: '#91d78a'
  secondary: '#785900'
  on-secondary: '#ffffff'
  secondary-container: '#fdc003'
  on-secondary-container: '#6c5000'
  tertiary: '#00450d'
  on-tertiary: '#ffffff'
  tertiary-container: '#055f18'
  on-tertiary-container: '#86d881'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#acf4a4'
  primary-fixed-dim: '#91d78a'
  on-primary-fixed: '#002203'
  on-primary-fixed-variant: '#0c5216'
  secondary-fixed: '#ffdf9e'
  secondary-fixed-dim: '#fabd00'
  on-secondary-fixed: '#261a00'
  on-secondary-fixed-variant: '#5b4300'
  tertiary-fixed: '#a3f69c'
  tertiary-fixed-dim: '#88d982'
  on-tertiary-fixed: '#002204'
  on-tertiary-fixed-variant: '#005312'
  background: '#f9f9f9'
  on-background: '#1a1c1c'
  surface-variant: '#e2e2e2'
typography:
  display-lg:
    fontFamily: Public Sans
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
  headline-md:
    fontFamily: Public Sans
    fontSize: 24px
    fontWeight: '600'
    lineHeight: 32px
  title-lg:
    fontFamily: Public Sans
    fontSize: 20px
    fontWeight: '600'
    lineHeight: 28px
  body-lg:
    fontFamily: Public Sans
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 26px
  body-md:
    fontFamily: Public Sans
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-lg:
    fontFamily: Public Sans
    fontSize: 14px
    fontWeight: '500'
    lineHeight: 20px
    letterSpacing: 0.1px
  label-sm:
    fontFamily: Public Sans
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  unit: 4px
  xs: 4px
  sm: 8px
  md: 16px
  lg: 24px
  xl: 32px
  margin-mobile: 16px
  gutter-mobile: 16px
  touch-target-min: 48px
---

## Brand & Style

The design system is anchored in the concept of the "Village Courtyard"—a communal space for gathering, transparency, and civic progress. The brand personality is **Institutional yet Approachable**, bridging the gap between formal government administration and rural community life.

The visual style follows a **Modern Corporate** direction, heavily influenced by Material 3 principles. It prioritizes extreme clarity and functional aesthetics to ensure users of all literacy levels can navigate services with confidence. The UI avoids unnecessary ornamentation, focusing instead on high-contrast elements and generous touch targets to ensure usability in challenging outdoor lighting conditions typical of rural environments.

## Colors

This design system utilizes a high-contrast palette optimized for legibility under direct sunlight.

- **Primary (Forest Green):** Used for primary actions, headers, and representing growth and government stability.
- **Secondary (Harvest Gold):** Reserved for highlights, notifications, and status alerts. It provides a warm contrast to the green, ensuring critical information is never missed.
- **Background:** A pure white (#FFFFFF) surface is used for the main body to maximize the contrast ratio for text.
- **Surface Tiers:** Soft greys are used for background grouping to separate content sections without reducing overall brightness.

## Typography

**Public Sans** is selected for its institutional heritage and exceptional legibility across both Latin and Kannada scripts (when paired with Noto Sans Kannada for fallback). 

The type scale is intentionally enlarged. The standard body size is set to 18px to accommodate elderly users and those with visual impairments. High-weight headers ensure that the hierarchy remains clear even at lower screen brightness levels. All text must maintain a minimum contrast ratio of 4.5:1 against its background.

## Layout & Spacing

The design system employs a **Fluid Grid** model optimized for mobile devices. 

- **Grid:** A 4-column grid for mobile handsets with 16px side margins.
- **Touch Targets:** Every interactive element—buttons, icons, links—must have a minimum hit area of 48x48dp to ensure accessibility for users with varying motor skills.
- **Rhythm:** A vertical 8px rhythm (2 units) is used to create consistent breathing room between content blocks, ensuring the interface feels organized and trustworthy.

## Elevation & Depth

Hierarchy is established using **Tonal Layers** and subtle **Ambient Shadows**. 

Following Material 3 standards, elevation is primarily communicated through surface color shifts. As components "rise," they receive a slightly lighter tint or a very soft, diffused shadow (12% opacity, 4px blur, 2px Y-offset). This creates a sense of tactile layering that guides the user’s eye toward actionable cards and buttons without creating visual clutter.

## Shapes

The design system utilizes **Rounded** corners to project a friendly and inclusive tone.

- **Cards & Dialogs:** Use 16px (1rem) corner radii to create a distinct, containerized look that separates government services into digestible "packets" of information.
- **Buttons:** Fully rounded (pill-shaped) for primary actions to distinguish them clearly from informational cards.
- **Inputs:** 8px (0.5rem) radius to maintain a professional, structured feel for data entry.

## Components

- **Buttons:** Primary buttons use the Dark Green background with white text. Secondary buttons use an outline style with a 2px stroke in Dark Green.
- **Cards:** White background with a 1px border (#E0E0E0) or elevation level 1. Corner radius must be 16px. Cards should contain clear "Action" footers.
- **Input Fields:** Outlined style with a 16px (body-md) font size. Labels must always be visible (never floating-only) to assist users with cognitive load.
- **Chips:** Used for filtering agricultural categories or application statuses. Use the Golden Yellow for "Pending" or "Active" states to draw attention.
- **Lists:** High-density lists with icons on the left and chevron indicators on the right. Minimum list item height is 56px to ensure easy tapping.
- **Progress Indicators:** Linear progress bars using a Dark Green fill on a light green track for long-running government processes (e.g., application reviews).