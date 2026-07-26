#!/usr/bin/env bash
# Requires the GitHub CLI (gh) to be installed and authenticated: gh auth login
# Run this from inside your cloned repo: bash docs/create-issues.sh

set -e

gh label create "user-story" --color "0E8A16" --description "User story" || true
gh label create "admin" --color "5319E7" || true
gh label create "doctor" --color "1D76DB" || true
gh label create "patient" --color "FBCA04" || true

# --- Admin ---
gh issue create --title "Admin: Log into the portal" --label "user-story,admin" \
  --body "As an Admin, I want to log into the portal with my username and password, so that I can securely manage the platform."
gh issue create --title "Admin: Add a new doctor" --label "user-story,admin" \
  --body "As an Admin, I want to add new doctors to the system, so that patients can book appointments with them."
gh issue create --title "Admin: Delete a doctor profile" --label "user-story,admin" \
  --body "As an Admin, I want to delete a doctor's profile, so that I can remove doctors who are no longer part of the clinic."
gh issue create --title "Admin: View usage statistics" --label "user-story,admin" \
  --body "As an Admin, I want to view a usage statistics dashboard, so that I can track how many appointments are booked each month."
gh issue create --title "Admin: Log out" --label "user-story,admin" \
  --body "As an Admin, I want to log out of the portal, so that I can protect system access on a shared computer."

# --- Doctor ---
gh issue create --title "Doctor: Log into the portal" --label "user-story,doctor" \
  --body "As a Doctor, I want to log into the portal, so that I can manage my appointments."
gh issue create --title "Doctor: View appointment calendar" --label "user-story,doctor" \
  --body "As a Doctor, I want to view my appointment calendar, so that I can stay organized."
gh issue create --title "Doctor: Mark unavailable time slots" --label "user-story,doctor" \
  --body "As a Doctor, I want to mark unavailable time slots, so that patients can only book times I am available."
gh issue create --title "Doctor: View patient details" --label "user-story,doctor" \
  --body "As a Doctor, I want to view patient details for upcoming appointments, so that I can prepare in advance."
gh issue create --title "Doctor: Add prescriptions" --label "user-story,doctor" \
  --body "As a Doctor, I want to add prescriptions for a patient after an appointment, so that they have a treatment record."
gh issue create --title "Doctor: Log out" --label "user-story,doctor" \
  --body "As a Doctor, I want to log out of the portal, so that my patient data stays secure."

# --- Patient ---
gh issue create --title "Patient: Sign up" --label "user-story,patient" \
  --body "As a Patient, I want to sign up with my email and password, so that I can book appointments online."
gh issue create --title "Patient: Log in" --label "user-story,patient" \
  --body "As a Patient, I want to log into the portal, so that I can manage my bookings."
gh issue create --title "Patient: Search for a doctor" --label "user-story,patient" \
  --body "As a Patient, I want to search for a doctor by name or specialty, so that I can find the right provider."
gh issue create --title "Patient: View doctor availability" --label "user-story,patient" \
  --body "As a Patient, I want to view a doctor's available time slots, so that I can pick a convenient time."
gh issue create --title "Patient: Book an appointment" --label "user-story,patient" \
  --body "As a Patient, I want to book an appointment with a doctor, so that I can receive care."
gh issue create --title "Patient: View appointment history" --label "user-story,patient" \
  --body "As a Patient, I want to view my upcoming and past appointments, so that I can track my medical history."
gh issue create --title "Patient: Cancel an appointment" --label "user-story,patient" \
  --body "As a Patient, I want to cancel an appointment, so that I can free up the slot if my plans change."
gh issue create --title "Patient: Log out" --label "user-story,patient" \
  --body "As a Patient, I want to log out of the portal, so that my personal data stays secure."

echo "All user story issues created."
