package kz.zoo;

import org.springframework.web.bind.annotation.*;
import java.sql.*;
import java.util.*;

@RestController
@RequestMapping("/zookeepers")
public class ZookeeperController {

    @GetMapping
    public List<Zookeeper> getAll() throws Exception {
        Connection conn = Database.getConnection();
        ResultSet rs = conn.createStatement()
                .executeQuery("SELECT * FROM zookeeper");

        List<Zookeeper> list = new ArrayList<>();
        while (rs.next()) {
            Zookeeper z = new Zookeeper();
            z.id = rs.getInt("id");
            z.name = rs.getString("name");
            z.age = rs.getInt("age");
            z.experience = rs.getInt("experience");
            list.add(z);
        }
        conn.close();
        return list;
    }

    @PostMapping
    public String create(@RequestBody Zookeeper z) throws Exception {
        Connection conn = Database.getConnection();
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO zookeeper(name, age, experience) VALUES (?, ?, ?)");
        ps.setString(1, z.name);
        ps.setInt(2, z.age);
        ps.setInt(3, z.experience);
        ps.executeUpdate();
        conn.close();
        return "Zookeeper added";
    }
}
