package hdf.hdf5lib.examples;

import hdf.hdf5lib.H5;

public class Main {
    public static void main(String[] args) {
        System.out.println("H5.H5open() = " + H5.H5open());
        System.out.println("H5.H5close() = " + H5.H5close());
    }
}