# eist25l02pb02-practice-go34gus

Java/Gradle project. This repository contains a small Java project using Gradle.

## What I added
- `.gitignore` with common Gradle/Java ignores
- This `README.md` with instructions for pushing the project to GitHub

## How to upload this project to GitHub (PowerShell)

Option A — You already created a GitHub repo (recommended):
1. In GitHub, create a new repository (do not initialize with a README). Copy the repository URL (HTTPS or SSH).
2. In PowerShell, run (from the project root):

```powershell
cd "c:\Users\241750\Cloud computing\EIST\eist25l02pb02-practice-go34gus"
# Initialize local git repo
git init
# Add files and commit
git add .
git commit -m "Initial commit"
# Add the remote (replace <repo-url> with your GitHub repo URL)
git remote add origin <repo-url>
# Push to GitHub (main or master depending on your preference)
git branch -M main
git push -u origin main
```

If you prefer `master` as the default branch, replace the branch commands accordingly.

Option B — Create the GitHub repo from your machine using GitHub CLI (`gh`) (if installed):

```powershell
# login if not already: gh auth login
cd "c:\Users\241750\Cloud computing\EIST\eist25l02pb02-practice-go34gus"
# Create repo on GitHub, set it public, add origin and push
gh repo create <username>/<repo-name> --public --source=. --remote=origin --push
```

Option C — If you use SSH, make sure your SSH key is added to GitHub and use the SSH repo URL instead of HTTPS.

## Notes on authentication
- For HTTPS pushes you will need to authenticate (GitHub will prompt for username/password or a personal access token depending on your Git client configuration).
- `gh auth login` can help configure authentication (supports browser and token flows).

## Next steps I can do for you
- I can initialize the git repo and make the initial commit here for you.
- If you give me the remote URL (or tell me you want me to create the remote via `gh` and confirm you are logged in), I can add the remote and push.

Tell me which of the above you want me to run, or paste the repository URL and I will push the project for you.
