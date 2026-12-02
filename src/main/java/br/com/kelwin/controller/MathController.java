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

    @RequestMapping("/sub/{numberOne}/{numberTwo}")
    public Double sub(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        return converted(numberOne) - converted(numberTwo);
    }

    @RequestMapping("/div/{numberOne}/{numberTwo}")
    public Double div(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        if(converted(numberOne) == 0 || converted(numberTwo) == 0) throw new IllegalArgumentException();
        if(numberOne.equals(numberTwo)){
            return 1.0;
        } else if(converted(numberOne) >= converted(numberTwo)){
            return converted(numberOne) / converted(numberTwo);
        } else {
            return converted(numberTwo) / converted(numberOne);
        }
    }

    @RequestMapping("/mult/{numberOne}/{numberTwo}")
    public Double mult(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        return converted(numberOne) * converted(numberTwo);
    }

    @RequestMapping("/average/{numberOne}/{numberTwo}")
    public Double average(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        return (converted(numberOne) + converted(numberTwo)) / 2;
    }

    @RequestMapping("/sqrt/{numberOne}/{numberTwo}")
    public Double sqrt(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo") String numberTwo
    ){
        if(!isNumber(numberOne) || !isNumber(numberTwo)) throw new UnsupportedOperationException("Please set a numeric value!");
        double x = converted(numberOne);
        for (int i = 1; i < converted(numberTwo); i++) {
            x *= converted(numberOne);
        }
        return x;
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
