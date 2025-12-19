Java.perform(function () {
  console.log("[*] PeopleData hook active");

  var Validation = Java.use("com.jakub.peopledata.data.Validation");

  Validation.isEmailValid.overload("java.lang.String").implementation = function (email) {
    console.log("[+] isEmailValid(" + email + ") -> forcing TRUE");
    return true;
  };

  console.log("[+] Hooked Validation.isEmailValid()");
});
