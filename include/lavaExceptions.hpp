#include <stdexcept>
#include <string>

#pragma once
#ifndef LAVA_EXCEPTIONS_HPP
#define LAVA_EXCEPTIONS_HPP

namespace lava {
        
    namespace exceptions {
        
        class java_syntax
        : public std::exception {
            const char* what() const noexcept override {
                return "Syntax error: Invalid Java syntax detected.";
            }
        };
    
    }

}

#endif // LAVA_EXCEPTIONS_HPP