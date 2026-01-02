package consultacep.main;

import consultacep.models.Address;
import consultacep.models.ArchiveGenerator;
import consultacep.models.LookUp;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual seu CEP? (apenas números)");
        var cep = scanner.nextLine();
        LookUp lookUp = new LookUp();
        Address address = lookUp.address(cep);

        ArchiveGenerator generator = new ArchiveGenerator();
        generator.generateArchive(address);

    }
}
