package com.example.icsr;

    import java.io.FileInputStream;
    import java.io.FileNotFoundException;
    import java.io.FileWriter;
    import java.io.IOException;
    import java.time.LocalDate;
    import java.time.LocalTime;
    import java.time.format.DateTimeFormatter;
    import java.util.ArrayList;
    import java.util.Scanner;

    public class Admin {
        ArrayList<String> events = new ArrayList<>();
        public ArrayList<Event> eventArrayList = new ArrayList<>();
        static int eventsNumber;
        private String path;

        public Admin() {
            loadFromPath(AppPaths.dataFile());
        }

        public Admin(String path) {
            loadFromPath(path);
        }

        private void loadFromPath(String sourcePath) {
            try {
                path = sourcePath;
                FileInputStream fileInputStream = new FileInputStream(sourcePath);
                Scanner inf = new Scanner(fileInputStream);

                while (inf.hasNext()) {
                    events.add(inf.nextLine());
                }
                eventsNumber = events.size() / 7;

                for (int i = 0; i < eventsNumber; i++) {
                    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                    LocalDate localDate = LocalDate.parse(events.get(7 * i + 3), dateTimeFormatter);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                    LocalTime localTime = LocalTime.parse(events.get(7 * i + 4), formatter);
                    Event ev = new Event(events.get(7 * i), events.get(7 * i + 1), events.get(7 * i + 2), localDate, localTime, events.get(7 * i + 5), Integer.parseInt(events.get(7 * i + 6)));
                    eventArrayList.add(ev);
                }
            } catch (FileNotFoundException e) {
                System.out.println("file not found");
            }
        }

        public void showEvents() {
            for (int i = 0; i < eventArrayList.size(); i++) {
                System.out.println(eventArrayList.get(i).getETitle());
                System.out.println(eventArrayList.get(i).getECategory());
                System.out.println(eventArrayList.get(i).getEDescreption());
                System.out.println(eventArrayList.get(i).getEDate());
                System.out.println(eventArrayList.get(i).getETime());
                System.out.println(eventArrayList.get(i).getELocation());
                System.out.println(eventArrayList.get(i).getEticketCapacity());
            }
        }

        public void addEvent(String title, String cat, String descrip, LocalDate date, LocalTime time, String loc, Integer cap) {
            try {
                FileWriter fileWriter = new FileWriter(path, true);

                DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                String dateString = date.format(formatDate);
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                String timeString = time.format(timeFormatter);
                fileWriter.write(title + "\n");
                fileWriter.write(cat + "\n");
                fileWriter.write(descrip + "\n");
                fileWriter.write(dateString + "\n");
                fileWriter.write(timeString + "\n");
                fileWriter.write(loc + "\n");
                fileWriter.write(Integer.toString(cap) + "\n");
                fileWriter.close();
                eventArrayList.add(new Event(title, cat, descrip, date, time, loc, cap));

            } catch (FileNotFoundException e) {
                System.out.println("file not found");
            } catch (IOException ex) {
                System.out.println("noooooo");
            }
        }

        public void deleteEvent(String d) {
            try {
                for (int i = 0; i < eventArrayList.size(); i++) {
                    if (eventArrayList.get(i).getETitle().equals(d)) {
                        eventArrayList.remove(i);
                        FileWriter fileWriter = new FileWriter(path, false);
                        for (Event event : eventArrayList) {
                            DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                            String dateString = event.getEDate().format(formatDate);
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                            String timeString = event.getETime().format(timeFormatter);
                            fileWriter.write(event.getETitle() + "\n");
                            fileWriter.write(event.getECategory() + "\n");
                            fileWriter.write(event.getEDescreption() + "\n");
                            fileWriter.write(dateString + "\n");
                            fileWriter.write(timeString + "\n");
                            fileWriter.write(event.getELocation() + "\n");
                            fileWriter.write(Integer.toString(event.getEticketCapacity()) + "\n");
                        }
                        fileWriter.close();
                    }
                }

            } catch (Exception e) {

            }
        }

        public void editEvent(Event evv, String newPhrase, String type) {
            try {
                for (int i = 0; i < eventArrayList.size(); i++) {
                    if (eventArrayList.get(i).getETitle().equals(evv.getETitle())) {
                        if (type.equals("title")) {
                            eventArrayList.get(i).setETitle(newPhrase);
                        }
                        if (type.equals("category")) {
                            eventArrayList.get(i).setECategory(newPhrase);
                        }
                        if (type.equals("description") || type.equals("decreption")) {
                            eventArrayList.get(i).setEDescreption(newPhrase);
                        }
                        if (type.equals("location")) {
                            eventArrayList.get(i).setELocation(newPhrase);
                        }
                        if (type.equals("capacity")) {
                            eventArrayList.get(i).setEticketCapacity(Integer.parseInt(newPhrase));
                        }
                        if (type.equals("date")) {
                            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                            LocalDate localDate = LocalDate.parse(newPhrase, dateTimeFormatter);
                            eventArrayList.get(i).setEDate(localDate);
                        }
                        if (type.equals("time")) {
                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                            LocalTime localTime = LocalTime.parse(newPhrase, formatter);
                            eventArrayList.get(i).setETime(localTime);
                        }

                        FileWriter fileWriter = new FileWriter(path, false);
                        for (Event event : eventArrayList) {
                            DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                            String dateString = event.getEDate().format(formatDate);
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                            String timeString = event.getETime().format(timeFormatter);
                            fileWriter.write(event.getETitle() + "\n");
                            fileWriter.write(event.getECategory() + "\n");
                            fileWriter.write(event.getEDescreption() + "\n");
                            fileWriter.write(dateString + "\n");
                            fileWriter.write(timeString + "\n");
                            fileWriter.write(event.getELocation() + "\n");
                            fileWriter.write(Integer.toString(event.getEticketCapacity()) + "\n");
                        }
                        fileWriter.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("file not found");
            }
        }
    }
