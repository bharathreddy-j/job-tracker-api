package com.bharath.jobtracker.company;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
@Service
@Transactional
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    
    }
    public CompanyResponse create(CompanyRequest request){
        if(companyRepository.existsByName(request.name())){
            throw new DuplicateCompanyException(request.name());
        }
        Company company = new Company();
        company.setName(request.name());
        company.setWebsite(request.website());
        company.setLocation(request.location());
        return CompanyResponse.from(companyRepository.save(company));
    }
    @Transactional (readOnly = true)
    public List<CompanyResponse> getAll(){
        return companyRepository.findAll().stream()
                .map(CompanyResponse::from)
                .toList(); 
        }

    @Transactional (readOnly = true)
    public CompanyResponse getById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new CompanyNotFoundException(id));
        return CompanyResponse.from(company);
        }
    public CompanyResponse update(Long id, CompanyRequest request){
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new CompanyNotFoundException(id));
       boolean nameChanged = !company.getName().equals(request.name());
       if(nameChanged && companyRepository.existsByName(request.name())){
           throw new DuplicateCompanyException(request.name());
       }
       company.setName(request.name());
       company.setWebsite(request.website());
       company.setLocation(request.location());
       return CompanyResponse.from(companyRepository.save(company));
    }
    public void delete(Long id){
      if (!companyRepository.existsById(id)) {
            throw new CompanyNotFoundException(id);
        }
        companyRepository.deleteById(id);
    }
}