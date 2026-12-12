#!/usr/bin/env bash
# Script to create a new module

#!/bin/bash
set -euo pipefail

# Color codes
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No color

# Function to display help message
show_help() {
  echo -e "${YELLOW}Maven Project Creator Script${NC}"
  echo "Usage: $0"
  echo
  echo "Prompts for:"
  echo "  - groupId (e.g., com.example.demo_project)"
  echo "  - artifactId (e.g., demo-project)"
  echo
  echo "Requirements:"
  echo "  - Maven must be installed and in your PATH"
  echo
}

# Handle --help or -h flags
if [[ "${1-}" =~ ^--help$|^-h$ ]]; then
  show_help
  exit 0
fi

# Check if mvn is available
if ! command -v mvn &> /dev/null; then
  echo -e "${RED}Error:${NC} Maven (mvn) is not installed or not in your PATH"
  exit 1
fi

# Prompt for groupId
read -rp "Enter groupId (e.g., com.example.demo-project): " GROUPID
if [[ -z "$GROUPID" || ! "$GROUPID" =~ ^[a-zA-Z0-9_.]+$ ]]; then
  echo -e "${RED}Error:${NC} Invalid or empty groupId"
  exit 1
fi

# Prompt for artifactId
read -rp "Enter artifactId (e.g., demo-project): " ARTIFACTID
if [[ -z "$ARTIFACTID" || ! "$ARTIFACTID" =~ ^[a-zA-Z0-9._-]+$ ]]; then
  echo -e "${RED}Error:${NC} Invalid or empty artifactId"
  exit 1
fi

# Generate project
echo -e "${YELLOW}Creating Maven project: $GROUPID:$ARTIFACTID...${NC}"
if mvn archetype:generate \
  -DgroupId="$GROUPID" \
  -DartifactId="$ARTIFACTID" \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DarchetypeVersion=1.4 \
  -DinteractiveMode=false; then
  echo -e "${GREEN}Success:${NC} Maven project created in ./$ARTIFACTID"
  echo -e "Next steps:\n  cd $ARTIFACTID\n  mvn package"
else
  echo -e "${RED}Failed:${NC} Could not create Maven project"
  exit 1
fi
