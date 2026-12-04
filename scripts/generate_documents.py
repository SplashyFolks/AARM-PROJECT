from pathlib import Path

from pptx import Presentation
from pptx.util import Inches, Pt
from pptx.dml.color import RGBColor
from docx import Document
from docx.shared import Inches as DocInches, Pt as DocPt

ROOT = Path(r"C:\Users\dudeb\OneDrive\Desktop\AARM PROJECT")
DOCS = ROOT / "docs"
ASSETS = ROOT / "assets"
DOCS.mkdir(exist_ok=True)

YELLOW = RGBColor(244, 197, 66)
BLUE = RGBColor(36, 120, 232)
PINK = RGBColor(243, 166, 200)
GREEN = RGBColor(98, 198, 161)
INK = RGBColor(23, 35, 58)
WHITE = RGBColor(255, 255, 255)

prs = Presentation()
prs.slide_width = Inches(13.333)
prs.slide_height = Inches(7.5)

def add_text(slide, text, left, top, width, height, size=20, color=INK, bold=False):
    box = slide.shapes.add_textbox(Inches(left), Inches(top), Inches(width), Inches(height))
    frame = box.text_frame
    frame.clear()
    p = frame.paragraphs[0]
    p.text = text
    p.font.name = "Aptos"
    p.font.size = Pt(size)
    p.font.bold = bold
    p.font.color.rgb = color
    return box

def title_slide(title, subtitle, accent=BLUE):
    slide = prs.slides.add_slide(prs.slide_layouts[6])
    slide.background.fill.solid()
    slide.background.fill.fore_color.rgb = YELLOW
    slide.shapes.add_shape(1, Inches(0), Inches(0), Inches(13.333), Inches(0.28)).fill.solid()
    slide.shapes[-1].fill.fore_color.rgb = accent
    add_text(slide, title, 0.8, 1.75, 11.8, 1.2, 38, INK, True)
    add_text(slide, subtitle, 0.85, 3.05, 10.8, 1.0, 22, INK)
    add_text(slide, "Lahore Garrison University  |  BS Software Engineering  |  Fall 2026", 0.85, 6.55, 11.8, 0.4, 13, INK)
    return slide

def content_slide(title, bullets, accent=BLUE, right_text=None):
    slide = prs.slides.add_slide(prs.slide_layouts[6])
    slide.background.fill.solid()
    slide.background.fill.fore_color.rgb = WHITE
    band = slide.shapes.add_shape(1, Inches(0), Inches(0), Inches(13.333), Inches(0.75))
    band.fill.solid()
    band.fill.fore_color.rgb = accent
    band.line.fill.background()
    add_text(slide, title, 0.55, 0.13, 12.2, 0.5, 26, INK, True)
    box = slide.shapes.add_textbox(Inches(0.75), Inches(1.25), Inches(7.2 if right_text else 11.8), Inches(5.5))
    tf = box.text_frame
    tf.clear()
    for i, bullet in enumerate(bullets):
        p = tf.paragraphs[0] if i == 0 else tf.add_paragraph()
        p.text = bullet
        p.level = 0
        p.font.name = "Aptos"
        p.font.size = Pt(20)
        p.font.color.rgb = INK
        p.space_after = Pt(14)
    if right_text:
        card = slide.shapes.add_shape(5, Inches(8.35), Inches(1.25), Inches(4.2), Inches(5.2))
        card.fill.solid()
        card.fill.fore_color.rgb = PINK
        card.line.fill.background()
        add_text(slide, right_text, 8.75, 1.75, 3.35, 4.2, 18, INK, True)
    return slide

title_slide("DUMPAIR", "Intelligent Repair-or-Replace Decision Support System", BLUE)
content_slide("The problem", [
    "Consumers lack organized fault, cost, and replacement information.",
    "Repair quotations vary and are difficult to judge.",
    "Past repair spending and repeated failures are often forgotten.",
    "Spare-part and appliance prices are scattered across shops."
], PINK)
content_slide("Our solution", [
    "Appliance profiles and repair history",
    "Structured symptom-based fault guidance",
    "Store-wise repair and replacement price comparison",
    "Explainable repair-versus-replace recommendation",
    "Offline-first SQLite use with Firebase roadmap"
], BLUE)
content_slide("Core decision engine", [
    "Repair cost ratio = repair cost / replacement cost x 100",
    "Below 30%: lower band",
    "30% to 60%: moderate band",
    "Above 60%: higher band",
    "Age and spending adjustments can move the result upward."
], GREEN, "Every recommendation shows the figures and rule behind it.")
content_slide("Android MVP built", [
    "Appliance inventory and add-appliance form",
    "Ceiling-fan and washing-machine symptom checklists",
    "Repair quotation input",
    "SQLite appliance and repair data",
    "Ratio, age, and past-spending calculation",
    "Bold, playful visual language inspired by the design reference"
], YELLOW)
content_slide("System architecture", [
    "XML presentation layer",
    "Java activities and decision logic",
    "SQLite local database",
    "Firebase-ready cloud roadmap",
    "Permitted API/scraping roadmap",
    "Modular database and networking classes"
], BLUE)
content_slide("Seven-day delivery plan", [
    "Day 1: requirements and research",
    "Days 2-3: categories, database, UI and Firebase setup",
    "Days 4-5: profiles, history, symptoms and API integration",
    "Day 6: estimation, comparison and decision engine",
    "Day 7: synchronization, testing, documentation and demo"
], PINK)
content_slide("Testing focus", [
    "Boundary values for the 30% and 60% ratio bands",
    "Positive and negative input validation",
    "Symptom-rule matching",
    "SQLite insert, update and retrieve operations",
    "Offline use and network failure handling",
    "Usability and repeatable recommendation results"
], GREEN)
content_slide("Future enhancements", [
    "Firebase authentication and synchronization",
    "Technician quotation comparison",
    "Shop directory with calls, WhatsApp and maps",
    "Permitted online price sources",
    "Repair and maintenance history",
    "Warranty information and location-aware shop ranking"
], BLUE)
title_slide("DUMPAIR", "Make the repair decision visible, structured, and explainable.", PINK)

pptx_path = DOCS / "DUMPAIR_Project_Presentation.pptx"
prs.save(pptx_path)

doc = Document()
doc.sections[0].top_margin = DocInches(0.65)
doc.sections[0].bottom_margin = DocInches(0.65)
title = doc.add_heading("DUMPAIR — Project Overview", 0)
title.alignment = 1

doc.add_heading("Project identity", 1)
doc.add_paragraph("Project Title: DUMPAIR – Intelligent Repair-or-Replace Decision Support System")
doc.add_paragraph("Course: Mobile Application Development")
doc.add_paragraph("Academic Session: Fall 2026")
doc.add_paragraph("Repository: AARM PROJECT")

doc.add_heading("What is happening in this project", 1)
doc.add_paragraph(
    "DUMPAIR is an Android application that helps a household decide whether to repair or replace "
    "a household appliance. The app combines appliance details, symptom answers, estimated repair "
    "cost, replacement price, appliance age, past repair spending, and repeat failures."
)

doc.add_heading("Current MVP", 1)
for item in [
    "Appliance inventory with seeded examples",
    "Add-appliance form",
    "Ceiling-fan and washing-machine symptom checklists",
    "Repair quotation input",
    "SQLite local storage",
    "Repair-cost-ratio result screen",
    "Age and past-spending adjustments",
    "Lower, moderate, and higher recommendation bands",
]:
    doc.add_paragraph(item, style="List Bullet")

doc.add_heading("Technical stack", 1)
doc.add_paragraph("Java, Android XML, SQLite, Android SDK, Gradle, and Android Studio.")

doc.add_heading("Decision formula", 1)
doc.add_paragraph("Repair cost ratio = Repair cost / Replacement cost x 100")
doc.add_paragraph("Below 30% = lower band; 30%-60% = moderate band; above 60% = higher band.")

doc.add_heading("Safety and limitations", 1)
doc.add_paragraph(
    "The application is decision support, not a guaranteed diagnosis. Repair costs are estimates "
    "and unsafe faults should be handled by a qualified technician."
)

docx_path = DOCS / "DUMPAIR_Project_Overview.docx"
doc.save(docx_path)

print(pptx_path)
print(docx_path)
