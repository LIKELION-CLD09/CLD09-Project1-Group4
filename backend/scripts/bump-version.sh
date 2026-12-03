#!/usr/bin/env bash

BUMP_TYPE="${1:-patch}"
VERSION_FILE="gradle.properties"

VERSION=$(./gradlew -q properties | awk '/^version:/ {print $2}')

IFS='.' read -r MAJOR MINOR PATCH <<< "$VERSION"

case "$BUMP_TYPE" in
    major)
        NEW_VERSION="$((MAJOR + 1)).0.0" ;;
    minor)
        NEW_VERSION="$MAJOR.$((MINOR + 1)).0" ;;
    patch)
        NEW_VERSION="$MAJOR.$MINOR.$((PATCH + 1))" ;;
esac

sed -i "s/^version=.*/version=$NEW_VERSION/" "$VERSION_FILE"

echo "$NEW_VERSION"
