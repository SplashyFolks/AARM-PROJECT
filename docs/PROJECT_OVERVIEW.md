# DUMPAIR — Project Overview

## Purpose

DUMPAIR helps households decide whether repairing an appliance is financially sensible or whether replacement deserves consideration. It brings appliance profiles, symptom guidance, repair estimates, past spending, and an explainable rule-based recommendation into one mobile experience.

## Problem solved

People commonly lack organized information about appliance faults, replacement prices, repair quotations, past repair spending, and repeated failures. DUMPAIR consolidates these factors so a consumer can review the evidence instead of making a rushed choice.

## User journey

1. Register or select an appliance.
2. Record the category, brand, purchase date, purchase price, replacement price, and expected life.
3. Answer category-specific symptom questions.
4. Enter a repair quotation.
5. Review the repair-cost ratio and the reasons that moved the decision into a band.
6. Use the result as a discussion starting point with a qualified technician.

## Technical implementation

The MVP uses Java, Android XML layouts, and the Android SQLite API. The database stores appliance profiles and a repair-history seed record. Activities separate the inventory, profile entry, symptom questionnaire, and recommendation screens.

## Proposed architecture

- **Presentation:** Android activities and XML layouts
- **Local data:** SQLite through `DbHelper`
- **Decision engine:** ratio calculation and configurable bands
- **Future cloud data:** Firebase Authentication and Firestore
- **Future network data:** permitted REST APIs and web sources
- **Future work:** technician quotations, shop directory, quote comparison, and synchronized repair history

## Safety and scope

DUMPAIR does not perform repairs, guarantee diagnosis, book technicians, process payments, or claim real-time prices. Unsafe appliance faults should be handled by a qualified technician.

## Deliverables

- Android Studio source project
- SQLite-backed MVP
- Technical project overview
- Project presentation
- Visual design reference
