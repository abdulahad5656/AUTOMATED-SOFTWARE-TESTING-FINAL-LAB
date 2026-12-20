describe('Menu Navigation Test', () => {

    it('Should navigate to all items using the menu', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').type('standard_user');
        cy.get('#password').type('secret_sauce');
        cy.get('#login-button').click();

        cy.get('.shopping_cart_link').click();
        cy.get('.title').should('have.text', 'Your Cart');

        cy.get('#react-burger-menu-btn').click();
        cy.get('#inventory_sidebar_link').click();

        cy.url().should('include', '/inventory.html');
        cy.get('.title').should('have.text', 'Products');

    });

});