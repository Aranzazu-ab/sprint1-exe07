package level1;

public class Main {
    public static void main(String[] args) {
        Worker worker01 = new Worker("Ana", "Perez", 25.00);
        System.out.println(worker01.getName() + " salary: " + worker01.calculateSalary(35.5));

        OnLineWorker workerOnline = new OnLineWorker("Claudia", "Jimenez", 25);
        System.out.println("Work modality: online. "+workerOnline.getName()+ " month salary: "+workerOnline.calculateSalary(35.5));

        OnSiteWorker workerOnsite = new OnSiteWorker("Estela", "Dominguez", 25);
        System.out.println("Work modality: onsite. "+workerOnsite.getName()+ " month salary: "+workerOnsite.calculateSalary(35.5));

        System.out.println("Deprecated method in Online Worker " + workerOnline.twoMonthsSalary(35.5));

        System.out.println("Deprecated method with @SuppressWarnings in Onsite Worker " + workerOnsite.completeWorkerName());//TODO get name y surname

    }
}
