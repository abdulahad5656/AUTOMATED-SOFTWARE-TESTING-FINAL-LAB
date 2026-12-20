describe('Custom Command Test', () => {

    it('Should login using the custom login command', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.login('standard_user', 'secret_sauce');

        cy.url().should('include', '/inventory.html');

        cy.get('.title')
            .should('have.text', 'Products');

    });

});