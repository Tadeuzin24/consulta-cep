package consultacep.models;

import com.google.gson.Gson;

import java.io.FileWriter;
import java.io.IOException;

public class ArchiveGenerator {

    public void generateArchive(Address address) throws IOException {

        Gson gson = new Gson().newBuilder().setPrettyPrinting().create();
        FileWriter writer = new FileWriter(address.cep() + ".json");
        writer.write(gson.toJson(address));
        writer.close();

    }

}
