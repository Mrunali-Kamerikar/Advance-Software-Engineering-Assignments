#!/bin/bash
echo "Building Admission Library..."
cd admission-library/src/main/java

echo "Compiling core classes..."
javac com/admission/core/*.java

echo "Compiling criteria classes..."
javac com/admission/criteria/*.java

echo "Compiling process classes..."
javac com/admission/process/*.java

echo "Compiling payment classes..."
javac com/admission/payment/*.java

echo "Compiling counselling classes..."
javac com/admission/counselling/*.java

echo "Compiling utility classes..."
javac com/admission/util/*.java

echo "Compiling dashboard..."
javac com/admission/dashboard/AdmissionDashboard.java

echo ""
echo "Build completed successfully!"
echo ""
echo "To run the dashboard, execute:"
echo "java com.admission.dashboard.AdmissionDashboard"
echo ""

cd ../../../../..