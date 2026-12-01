# Pharmacy Refill Reminder (JAVA-P012)

A beginner-level Java console project for maintaining patient medicine records and refill reminders.

## Features
1. Add a patient and their medicine details.
2. Calculate approximate days of stock remaining and expected refill date.
3. Show medicines that have reached their refill reminder level.
4. Add stock when a refill is completed.
5. Show a patient-wise medicine and stock summary.
6. Save records in a local text file (`medicines.txt`).

## Java concepts used
- Classes and objects (OOP)
- ArrayList
- Comparator
- File handling (BufferedReader and FileWriter)
- Lambda expression
- Streams

This version uses file handling instead of JDBC to keep the project suitable for a beginner Java lab project.

## Run in Eclipse
1. Open Eclipse.
2. Select **File > Import**.
3. Select **General > Existing Projects into Workspace** and click **Next**.
4. Choose **Select root directory > Browse**.
5. Select the `Pharmacy_Refill_Reminder` folder (the folder containing `src` and `README.md`).
6. Select the detected project and click **Finish**.
7. In Package Explorer, open `src > pharmacyrefill`.
8. Right-click `PharmacyRefillApp.java`.
9. Choose **Run As > Java Application**.

If Eclipse does not recognize it as a Java project:
- Right-click the project > **Configure > Convert to Java Project**, if that option is available.
- Or create a new Java Project named `Pharmacy_Refill_Reminder` and copy the `pharmacyrefill` package into its `src` folder.

## Run from terminal (optional)
Open a terminal inside the project folder and run:

```bash
javac -d bin src/pharmacyrefill/*.java
java -cp bin pharmacyrefill.PharmacyRefillApp
```

Use JDK 8 or newer. `LocalDate`, streams and lambdas are used.

## Git commands
Open a terminal in the project folder:

```bash
git init
git add .
git commit -m "Add Pharmacy Refill Reminder Java project"
```

Create an empty repository on GitHub. Then copy the repository URL and run:

```bash
git branch -M main
git remote add origin YOUR_GITHUB_REPOSITORY_URL
git push -u origin main
```

Replace `YOUR_GITHUB_REPOSITORY_URL` with the URL copied from your own GitHub repository.
