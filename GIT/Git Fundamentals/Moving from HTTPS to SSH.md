# Generate SSH key pair
ssh-keygen -t ed25519 -C "rahul@example.com"

# Start SSH agent
eval "$(ssh-agent -s)"

# Add private key to SSH agent
ssh-add ~/.ssh/id_ed25519

# Display public key
cat ~/.ssh/id_ed25519.pub

# Test SSH connection to GitHub
ssh -T git@github.com

# Change origin URL from HTTPS to SSH
git remote set-url origin git@github.com:rahul/payroll.git

# Verify remote URL
git remote -v