package br.com.kelwin.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ) throws Exception{
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        return converted(numberOne) + converted(numberTwo);
    }

    @RequestMapping("/math/{numberOne}/{numberTwo}")
    public Double sub(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        return converted(numberOne) - converted(numberTwo);
    }

    private Double converted(String strNumber) throws IllegalArgumentException{
        if(strNumber == null || strNumber.isEmpty()) throw new UnsupportedOperationException("Please set a numeric value!");
        String number = strNumber.replace(",", ".");
        return Double.parseDouble(number);
    }

    private Boolean isNumber(String strNumber) {
        if(strNumber == null || strNumber.isEmpty()) return false;
        String number = strNumber.replace(",", "."); //Trocando virgulas por ponto para numeros americanos
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
