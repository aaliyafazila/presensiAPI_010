package com.example.presensi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private PresensiRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // Check if the attendance table is empty?
        if (repository.count() == 0) {
            System.out.println("Attendance table is empty. Generating 200 dummy data...");

            List<Presensi> dummyDataList = new ArrayList<>();
            Random random = new Random();

            // List of TRPL Courses
            String[] namaMk = {"Mobile Programming", "Web Programming", "Database System", 
                    "Computer Network", "Software Engineering"};
            String[] kodeMk = {"TRPL205", "TRPL201", "TRPL203", "TRPL204", "TRPL202"};

            // List of Lecturers (Order matches the course array above)
            String[] dosenList = {"Mr. Budi", "Ms. Rina", "Mr. Andi", "Ms. Siti", "Mr. Joko"};

            // Status probability: 70% Present, 15% Absent, 15% Late
            String[] statusOpsi = {"Present", "Present", "Present", "Present", "Present", "Present", 
                    "Present", "Absent", "Absent", "Late"};

            // Semester start date (Example: 1 February 2026)
            LocalDate startDate = LocalDate.of(2026, 2, 1);

            // Generate 200 data for NIM: 0325260031
            for (int i = 1; i <= 200; i++) {
                Presensi p = new Presensi();

                // Select course randomly
                int mkIndex = random.nextInt(namaMk.length);
                p.setKodeMk(kodeMk[mkIndex]);
                p.setCourse(namaMk[mkIndex]);

                // Random date (Advance 1-3 days from the previous date)
                startDate = startDate.plusDays(random.nextInt(3));
                p.setDate(startDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

                // Random time between 07:00 and 15:00
                int jam = 7 + random.nextInt(8);
                int menit = random.nextInt(60);
                int detik = random.nextInt(60);
                LocalTime randomTime = LocalTime.of(jam, menit, detik);
                p.setJamPresensi(randomTime.format(DateTimeFormatter.ofPattern("HH:mm:ss")));

                // Session 1 to 14 repeating
                p.setPertemuanKe((i % 14) + 1);

                p.setStatus(statusOpsi[random.nextInt(statusOpsi.length)]);

                //NIM
                p.setNimMhs("0920240010");

                p.setRuangan("Lab Komputer" + (random.nextInt(3) + 1));

                p.setDosenPengampu(dosenList[mkIndex]);

                dummyDataList.add(p);
            }

            repository.saveAll(dummyDataList);

            System.out.println("berhasil menyimpann 200 data dummy ke database SQLlite!");
        } else {
            System.out.println("Data presensi sudah ada, lewati proses seeding.");
        }

        }
    }