package com.telran.cars.models;

import com.telran.cars.dto.*;
import com.telran.cars.dto.enums.CarsReturnCode;
import telran.net.protocol.ProtocolJava;
import telran.net.protocol.RequestJava;
import telran.net.protocol.ResponseJava;
import telran.net.protocol.TCPResponseCode;

import java.io.Serializable;

import static com.telran.cars.api.APIConstans.*;
import static telran.net.protocol.TCPResponseCode.OK;
import static telran.net.protocol.TCPResponseCode.WRONG_REQUEST;


public class RentCompanyProtocol implements ProtocolJava {
    IRentCompany company;


    public RentCompanyProtocol(IRentCompany company) {
        this.company = company;
    }

    public ResponseJava getResponse(RequestJava request) {
        String type = request.requestType;
        Serializable data = request.requestData;

        switch (type) {
            // ==== Car Cases ====
            case ADD_CAR:
                return _car_add(data);
            case GET_CAR:
                return _car(data);
            case RENT_CAR:
                return _car_rent(data);
            case REMOVE_CAR:
                return _car_remove(data);
            case RETURN_CAR:
                return _car_return(data);

            // ==== Driver Cases ====
            case ADD_DRIVER:
                return _driver_add(data);
            case GET_DRIVER:
                return _driver(data);
            case GET_DRIVER_CARS:
                return _drivers_car(data);
            case GET_CARS_DRIVER:
                return _car_drivers(data);
            case GET_MOST_ACTIVE_DRIVER:
                return _drivers_active(data);

            // ==== Model Cases ====
            case ADD_MODEL:
                return _model_add(data);
            case GET_MODEL:
                return _model(data);
            case REMOVE_MODEL:
                return _model_remove(data);
            case GET_MODEL_CARS:
                return _model_cars(data);
            case GET_MODELS_CAR:    //get model names
                return _models_car(data);
            case GET_MOST_POPULAR_MODELS:
                return _models_popular(data);
            case GET_MOST_PROFITABLE_MODELS:
                return _models_profitable(data);

            // ==== Record Cases ====
            case GET_RECORDS:
                return _records(data);

            case "SAVE":
                return _save(data);

            default:
                return new ResponseJava(TCPResponseCode.UNKNOWN, null);
        }



       // return null;
    }

    private ResponseJava _records(Serializable data) {

        try {
            StatisticsData statData = (StatisticsData) data;
            Serializable responseData = (Serializable) company.getRentRecordsAtDate(statData.getFromDate(), statData.getToDate());
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }

    }

    private ResponseJava _models_profitable(Serializable data) {
        try {
            StatisticsData statData = (StatisticsData) data;
            Serializable responseData = (Serializable)
                    company.getMostProfitableCarModels(statData.getFromDate(), statData.getToDate());
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _models_popular(Serializable data) {
        try {
            StatisticsData statData = (StatisticsData) data;
            Serializable responseData = (Serializable) company.getMostPopularCarModels(statData.getFromDate(),
                    statData.getToDate(), statData.getFromAge(), statData.getToAge());
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _models_car(Serializable data) {
        try {
            Serializable responseData = (Serializable) company.getModelNames();
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _model_cars(Serializable data) {
        try {
            Serializable responseData = (Serializable) company.getCarsByModel((String) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _model_remove(Serializable data) {
        try {
            Serializable responseData = (Serializable) company.removeModel((String) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _model(Serializable data) {
        try {
            Serializable responseData = company.getModel((String) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _model_add(Serializable data) {
        try {
            Model model = (Model) data;
            Serializable code = company.addModel(model);
            return new ResponseJava(OK, code);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _drivers_active(Serializable data) {
        try {
            Serializable responseData = (Serializable) company.getMostActiveDrivers();
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _car_drivers(Serializable data) {
        try {
            Serializable responseData = (Serializable) company.getDriversByCar((String) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }

    }

    private ResponseJava _drivers_car(Serializable data) {
        try {
            Serializable responseData = (Serializable) company.getDriversByCar((String) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _driver(Serializable data) {
        try {
            Serializable responseData = company.getDriver((Long) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _driver_add(Serializable data) {
        try {
            Driver driver = (Driver) data;
            Serializable code = company.addDriver(driver);
            return new ResponseJava(OK, code);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _car_return(Serializable data) {
        try {
            ReturnCarData returnCarData = (ReturnCarData) data;
            Serializable responseData = (Serializable) company.returnCar(returnCarData.getRegNumber(), returnCarData.getLicenseId(), returnCarData.getReturnDate(), returnCarData.getDamages(), returnCarData.getTankPercent());
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _car_remove(Serializable data) {
        try {
            String regNumber = (String) data;
            Serializable responseData = (Serializable) company.removeCar(regNumber);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _car_rent(Serializable data) {
        try {
            RentCarData rentData = (RentCarData) data;
            CarsReturnCode code = company.rentCar(
                    rentData.getRegNumber(),
                    rentData.getLicenseId(),
                    rentData.getRentDate(),
                    rentData.getRentDays());
            return new ResponseJava(OK, code);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _car(Serializable data) {
        try {
            Serializable responseData = company.getCar((String) data);
            return new ResponseJava(OK, responseData);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }

    private ResponseJava _car_add(Serializable data) {
        try {
            Car car = (Car) data;
            CarsReturnCode code = company.addCar(car);
            return new ResponseJava(OK, code);
        } catch (Exception e) {
            return wrongRequest(e.getMessage());
        }
    }
    

    private ResponseJava wrongRequest(String message) {
        return new ResponseJava(WRONG_REQUEST, message);
    }

    private ResponseJava _save(Serializable data) {
        ((RentCompanyEmbedded)company).save("company.data");
        return new ResponseJava(OK, data);
    }

}

