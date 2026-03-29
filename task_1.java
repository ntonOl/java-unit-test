@Test
public void checkIsAdultWhenAgeIsMoreThan18True() {
    Program program = new Program();
    boolean isAdult = program.checkIsAdult(19);

    assertEquals("Если лет больше 18, должно быть true.", true, isAdult);

}