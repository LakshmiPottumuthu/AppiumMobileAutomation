# Define variables
PROJECT_DIR=$(pwd)

BUNDLETOOL_URL="https://github.com/google/bundletool/releases/download/1.15.6/bundletool-all-1.15.6.jar"
BUNDLETOOL_PATH="$PROJECT_DIR/src/main/resources/bundletool.jar"
AAB_FILE="$PROJECT_DIR/src/main/resources/resumeLibrary.aab"
OUTPUT_DIR="$PROJECT_DIR/src/main/resources/output"
APK_NAME="app.apk"

# Create output directory if it doesn't exist
mkdir -p $OUTPUT_DIR

# Remove existing bundletool.jar if it exists
if [ -f "$BUNDLETOOL_PATH" ]; then
    rm -f "$BUNDLETOOL_PATH"
fi

# Download bundletool.jar
curl -o "$BUNDLETOOL_PATH" -L "$BUNDLETOOL_URL"

# Check if the download was successful
if [ $? -eq 0 ]; then
    echo "bundletool.jar downloaded successfully."
else
    echo "Error downloading bundletool.jar."
    exit 1
fi

#Convert .aab to .apk WITHOUT SIGNING

# Remove existing .apks file if it exists
if [ -f "$OUTPUT_DIR/app.apks" ]; then
    rm -f "$OUTPUT_DIR/app.apks"
fi

java -jar "$BUNDLETOOL_PATH" build-apks \
    --bundle="$AAB_FILE" \
    --output="$OUTPUT_DIR/app.apks" \
    --mode=universal \
    --overwrite
if [ $? -eq 0 ]; then
    echo "APKs generated successfully (Unsigned)."
else
    echo "Error generating APKs."
    exit 1
fi

#Extract APK from the .apks file

# Remove old extracted files to avoid conflicts
rm -rf "$OUTPUT_DIR/universal.apk" "$OUTPUT_DIR/toc.pb"

unzip -q "$OUTPUT_DIR/app.apks" -d "$OUTPUT_DIR"

# Find the universal APK file
APK_FILE=$(find "$OUTPUT_DIR" -name "*.apk" | grep "universal")

if [ -f "$APK_FILE" ]; then
    mv "$APK_FILE" "$OUTPUT_DIR/$APK_NAME"
else
    echo "Error: Universal APK not found!"
    exit 1
fi
echo "Conversion completed successfully!"