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

    public class User {

        ArrayList<String> events = new ArrayList<>();
        public ArrayList<Event> eventArrayList = new ArrayList<>();
        static int eventsNumber;
        private String path;

        public User() {
            loadFromPath(AppPaths.dataFile());
        }

        public User(String path) {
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

        public void toCart(String title) {
            try {
                for (int i = 0; i < eventArrayList.size(); i++) {
                    if (eventArrayList.get(i).getETitle().equals(title)) {
                        editCap(i);
                        FileWriter fileWriter = new FileWriter(AppPaths.cartFile(), true);

                        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                        String dateString = eventArrayList.get(i).getEDate().format(formatDate);
                        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                        String timeString = eventArrayList.get(i).getETime().format(timeFormatter);
                        fileWriter.write(eventArrayList.get(i).getETitle() + "\n");
                        fileWriter.write(eventArrayList.get(i).getECategory() + "\n");
                        fileWriter.write(eventArrayList.get(i).getEDescreption() + "\n");
                        fileWriter.write(dateString + "\n");
                        fileWriter.write(timeString + "\n");
                        fileWriter.write(eventArrayList.get(i).getELocation() + "\n");
                        fileWriter.write(Integer.toString(eventArrayList.get(i).getEticketCapacity()) + "\n");
                        fileWriter.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("file not found");
            }
        }

        public void delete(String s) {
            try {
                int i = 0;
                while (!(eventArrayList.get(i).getETitle().equals(s))) {
                    i++;
                }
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

            } catch (Exception e) {

            }
        }

        public void editCap(int j) throws IOException {
            eventArrayList.get(j).setEticketCapacity(eventArrayList.get(j).getEticketCapacity() - 1);
            FileWriter fileeWriter = new FileWriter(path, false);
            for (Event event : eventArrayList) {
                DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                String dateString = event.getEDate().format(formatDate);
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                String timeString = event.getETime().format(timeFormatter);
                fileeWriter.write(event.getETitle() + "\n");
                fileeWriter.write(event.getECategory() + "\n");
                fileeWriter.write(event.getEDescreption() + "\n");
                fileeWriter.write(dateString + "\n");
                fileeWriter.write(timeString + "\n");
                fileeWriter.write(event.getELocation() + "\n");
                fileeWriter.write(Integer.toString(event.getEticketCapacity()) + "\n");
            }
            fileeWriter.close();
        }

    }
