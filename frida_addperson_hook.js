Java.perform(function () {
  console.log("[*] Hooking PeopleViewModel.addPerson");

  var VM = Java.use("com.jakub.peopledata.ui.viewmodel.PeopleViewModel");

  VM.addPerson.implementation = function (
    firstName,
    lastName,
    birthDate,
    phone,
    email,
    address
  ) {
    console.log("[+] addPerson intercepted!");
    console.log("    firstName = " + firstName);
    console.log("    email BEFORE = " + email);

    // podmieniamy email niezależnie od UI
    email = "hacked@example.com";

    console.log("    email AFTER = " + email);

    return this.addPerson(
      firstName,
      lastName,
      birthDate,
      phone,
      email,
      address
    );
  };
});
