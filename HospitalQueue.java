import java.util.PriorityQueue;

public class HospitalQueue {
    static class Patient {
        private String name;
        private int priority; // 1 - critical, 2 - serious, 3 - medium, 4 - low
        private String address;
        private String cpf;
        private String phoneNumber;

        public Patient(String name, int priority, String address, String cpf, String phoneNumber) {
            this.name = name; 
            this.priority = priority;
            this.address = address;
            this.cpf = cpf;
            this.phoneNumber = phoneNumber;
        }

        public int getPriority() {
            return priority;
        }

        public String getName() {
            return name;
        }
        public String getAddress() {
            return address;
        }
        public String getCpf() {
            return cpf;
        }
        public String getPhoneNumber() {
            return phoneNumber;
        }
    }
    static class Case implements Comparable<Case> {
        private String description;
        private Patient patient;

        public Case(String description, Patient patient) {
            this.description = description;
            this.patient = patient;
        }
        public Patient getPatient() {
            return patient;
        }
        public int compareTo(Case otherCase) {
            return Integer.compare(this.patient.getPriority(), otherCase.patient.getPriority());
        }
                public String toString() {
                    return "Case: " + description + ", Patient: " + patient.getName() + ", Priority: " + patient.getPriority() + ", Address: " + patient.getAddress() + ", CPF: " + patient.getCpf() + ", Phone: " + patient.getPhoneNumber();
                }
            }
            public static void main(String[] args) {
                PriorityQueue<Case> caseQueue = new PriorityQueue<>();
                Patient patient1 = new Patient ("Rodrigo", 2, "Rua das Orquídeas, 482 – Vila Mariana, São Paulo/SP", "859.647.310-76", "(13) 99842-7561");
                Patient patient2 = new Patient ("Lucas", 1, "Avenida Central, 971 – Centro, Florianópolis/SC", "605.372.194-02", "(62) 99127-8430");
                Patient patient3 = new Patient ("Sabrina", 4, "Rua Esperança, 215 – Meireles, Fortaleza/CE", "731.409.852-18","(47) 99751-6289" );
                Patient patient4 = new Patient ("João", 3, "Travessa das Acácias, 104 – Jardim Goiás, Goiânia/GO", "092.584.761-30", "(85) 98632-1745");
                Patient patient5 = new Patient ("Matheus", 2, "Rua das Palmeiras, 332 – Jardim Botânico, Rio de Janeiro/RJ", "487.216.903-54", "(19) 99284-5603");


                caseQueue.add(new Case("3rd-degree burns", patient1));
                caseQueue.add(new Case("Head trauma", patient2));
                caseQueue.add(new Case("Broken Finger", patient3));
                caseQueue.add(new Case("High fever", patient4));
                caseQueue.add(new Case("Respiratory Infection", patient5));

               
                while (!caseQueue.isEmpty()) {
                   Case nextCase = caseQueue.peek();
                   System.out.println("Attending to: " + nextCase);
                   caseQueue.poll();
                   System.out.println("Remaining cases in queue: " + caseQueue.size());
                   System.out.println("Finished attending: " + nextCase);
                }
            }
        }
    
    