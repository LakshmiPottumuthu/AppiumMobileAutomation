#!/bin/bash

EXPO_TOKEN="cYcUZLNiAHjqCW3Ry1gG3anra4cwqersEiB-aTXQ"

# Fetch the latest build URL
BUILD_URL=$(curl -X POST "https://expo.dev/graphql" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $EXPO_TOKEN" \
  -d '{
    "query": "query { builds(accountName: \"resume-library-staging\", appId: \"58e67db7-df86-4622-ad50-1475e6412eeb\", platform: ANDROID, first: 1) { edges { node { artifacts { buildUrl } } } } }"
  }' | jq -r '.data.builds.edges[0].node.artifacts.buildUrl')

# Check if URL was retrieved successfully
if [ -n "$BUILD_URL" ]; then
  echo "Downloading latest build from: $BUILD_URL"
  curl -o latest-build.aab -L "$BUILD_URL"
  echo "Download complete: latest-build.aab"
else
  echo "Error: Could not retrieve build URL!"
  exit 1
fi

