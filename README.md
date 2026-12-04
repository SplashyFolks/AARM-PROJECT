# DUMPAIR

**Repository:** AARM PROJECT

DUMPAIR is an Android Studio MVP for making repair-or-replace decisions for household appliances. It follows the submitted DUMPAIR project proposal and uses Java, XML, SQLite, and an offline-first architecture.

## Features included in this MVP

- Appliance inventory with seeded fan and washing-machine examples
- Add-appliance form with category, brand, purchase date, prices, and expected life
- Category-specific symptom checklists
- Matched-rule count
- Repair quotation input
- Explainable repair-cost-ratio calculation
- Age and past-repair-spending adjustments
- Lower, moderate, and higher decision bands
- Local SQLite storage
- Visual style inspired by the supplied bold, playful design reference

## Android Studio setup

1. Open Android Studio.
2. Choose **Open** and select this repository folder.
3. Let Gradle sync when prompted.
4. Run on an Android emulator or phone with API 26 or newer.

## Project structure

```text
app/src/main/java/com/aarm/dumpair/
  DbHelper.java
  Appliance.java
  MainActivity.java
  AddApplianceActivity.java
  SymptomActivity.java
  ResultActivity.java
app/src/main/res/layout/
docs/
assets/
```

## Decision logic

```text
repair cost ratio = selected repair quotation / replacement cost x 100
< 30%       lower band
30%-60%     moderate band
> 60%       higher band
```

The proposal's age, frequency, and spending adjustments can increase the result by at most one band. This MVP implements the age and spending adjustments; frequency and cloud synchronization are documented roadmap features.

## Proposed team responsibilities

- Project coordination, architecture, and decision engine
- Appliance profiles, SQLite, Firebase, and repair history
- Symptom guidance, diagnostic rules, and price estimation
- XML interface, quotation comparison, and testing

## Important limitation

DUMPAIR provides estimates and decision support. It is not a guaranteed diagnosis and does not replace a qualified technician.
