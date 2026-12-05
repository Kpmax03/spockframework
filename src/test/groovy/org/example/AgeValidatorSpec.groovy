package org.example

import spock.lang.Specification
import spock.lang.Unroll

class AgeValidatorSpec extends Specification{

    @Unroll
    def "should test age = #a with res = #expected age"(){
        given:
        def ageValidator = new AgeValidator();
        when:
        boolean res = ageValidator.checkAge(a);
        then:
        res==expected
        where:
        a||expected
        17||false
        18||true
        19||true
        59||true
        60||true
        61||false
    }

}
