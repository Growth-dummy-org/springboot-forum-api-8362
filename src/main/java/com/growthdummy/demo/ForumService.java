package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ForumService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Forum> items = new ArrayList<>();
    private long seq = 0;

    public List<Forum> findAll() {
        return items;
    }

    public Forum create(String name) {
        Forum item = new Forum(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Forum item) {
        System.out.println("created forum " + item.getId());
    }
}
