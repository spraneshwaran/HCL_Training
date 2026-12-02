# Git & GitHub – Practical Learning Guide

This folder contains my hands-on practice and learning materials for **Git and GitHub**, covering version control fundamentals, repository management, branching, merging, SSH authentication, and real-world collaboration workflows.

The objective is to understand how developers manage source code, track changes, collaborate with teams, and maintain project history using Git.

## 📚 Topics Covered

### 1. Git Fundamentals

Learn the essential commands used in everyday development.

| Command / Concept | Description |
|---|---|
| `git init` | Initialize a new local repository |
| `git clone` | Copy an existing remote repository |
| `git status` | Check the current working tree status |
| `git add` | Stage changes for the next commit |
| `git commit` | Record staged changes |
| `git push` | Upload local commits to a remote repository |
| `git pull` | Fetch and integrate remote changes |
| `git fetch` | Download remote changes without integrating them |
| `git log` | View commit history |
| `git diff` | Compare file changes |
| `git remote` | Manage remote repository connections |
| `.gitignore` | Specify untracked files Git should ignore |

### 2. Git Configuration and SSH

Understand how to configure Git and securely connect to GitHub.

- Configure Git username and email.
- Generate SSH key pairs using Ed25519.
- Understand public and private keys.
- Configure and use the SSH agent.
- Add an SSH public key to GitHub.
- Test SSH authentication.
- Switch remote URLs from HTTPS to SSH.

### 3. Branching and Merging

Learn how multiple developers can work on different features without directly modifying the main branch.

| Command | Description |
|---|---|
| `git branch` | List and manage branches |
| `git switch` | Switch between branches |
| `git switch -c` | Create and switch to a new branch |
| `git merge` | Integrate changes from another branch |
| `git rebase` | Reapply commits on top of another base |
| `git branch -d` | Delete a merged local branch |
| `git push -u` | Push a branch and configure upstream tracking |

### 4. Merge Conflict Resolution

Practise handling situations where Git cannot automatically combine changes.

- Understand why merge conflicts occur.
- Identify conflicting files.
- Resolve conflicts manually.
- Complete a merge after resolving conflicts.
- Resolve conflicts during an interactive rebase.
- Understand the difference between merge and rebase.

### 5. Team Collaboration

Understand practical workflows followed by development teams.

- Clone an existing repository.
- Create feature branches.
- Commit changes with meaningful messages.
- Fetch and integrate teammate changes.
- Handle rejected pushes.
- Create and review Pull Requests.
- Merge approved changes into the main branch.
- Clean up completed feature branches.

## 📂 Repository Structure

```text
GIT/
│
├── Git Fundamentals/
│   ├── Configuring Identity and Making the First Commit.md
│   ├── Joining a Team by Cloning the Repository.md
│   ├── Committing Only the Finished Work.md
│   ├── Fixing the Last Commit Before Pushing.md
│   ├── Keeping Passwords and Build Files Out of Git.md
│   ├── Moving from HTTPS to SSH.md
│   ├── Publishing a Local Project to GitHub.md
│   ├── Push Rejected Syncing with Teammates.md
│   └── Starting Version Control for a Billing Project.md
│
├── Branching and Merging/
│   ├── Building a Feature Without Touching main.md
│   ├── Cancelling a Risky Merge.md
│   ├── Conflict in the Middle of a Rebase.md
│   ├── Merge or Rebase on a Shared Branch.md
│   ├── Merging Parallel Work with a Merge Commit.md
│   ├── Merging a Finished Feature in a Straight Line.md
│   ├── Rebasing a Feature onto the Latest main.md
│   ├── Release Week Feature Branch to Production.md
│   ├── Renaming and Cleaning Up Branches.md
│   └── Resolving a Merge Conflict in the Website Title.md
│
└── Git Command Practice Questions.pdf
```

## 🛠️ Tools Used

- Git
- GitHub
- Git Bash
- Visual Studio Code
- SSH
- Windows Terminal

## 🎯 Learning Objectives

- Understand version control and Git repository management.
- Become comfortable with everyday Git commands.
- Maintain clean and meaningful commit history.
- Understand local and remote repository synchronization.
- Practise branching and merging strategies.
- Resolve merge conflicts confidently.
- Use SSH authentication for GitHub connectivity.
- Understand collaborative development workflows.

## 💻 Basic Git Workflow

The following is a typical workflow for uploading project changes:

```bash
# Initialize a repository
git init

# Check repository status
git status

# Stage changes
git add .

# Commit changes
git commit -m "Add initial project files"

# Connect to GitHub
git remote add origin <repository-url>

# Push to GitHub
git push -u origin main

# Get the latest remote changes
git pull origin main
```

## 📖 How to Use This Folder

1. Start with Git Fundamentals.
2. Practise each command using a separate local repository.
3. Follow the SSH setup exercises to connect with GitHub.
4. Continue with Branching and Merging.
5. Practise merge conflicts using separate branches.
6. Attempt the Git command practice questions.

## 🚀 Future Learning Goals

- Interactive rebase and commit history management.
- Git stash and cherry-pick.
- Git tags and release management.
- Pull Request review workflows.
- GitHub Actions and CI/CD fundamentals.
- Advanced Git troubleshooting.

## 👨‍💻 Author

**Praneshwaran S**

GitHub: [@spraneshwaran](https://github.com/spraneshwaran)

---

*This folder is continuously updated with practical Git exercises, command references, and version-control learning materials.*
