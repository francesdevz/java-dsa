package org.example.ImmutableClasses;

import java.util.List;

public class Names {

    private final List<String> listOfName;

    Names(List<String> name) {
        this.listOfName = List.copyOf(name);
    }

}
