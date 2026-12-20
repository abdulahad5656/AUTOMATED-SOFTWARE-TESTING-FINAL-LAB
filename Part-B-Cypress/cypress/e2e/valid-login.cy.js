describe('Valid Login Test', () => {

    it('Should login with correct credentials', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.url().should('include', '/inventory.html');
        cy.get('.title').should('have.text', 'Products');

    });

});