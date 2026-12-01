package org.example.ImmutableClasses;

import java.util.List;

public class Names {

    private final List<String> listOfName;

    public Names(List<String> name) {
        this.listOfName = List.copyOf(name);
    }

    public List<String> getListOfName() {
        return this.listOfName;
    }

}
