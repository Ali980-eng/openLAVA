#include <stdexcept>
#include <string>

#pragma once
#ifndef OPENLDK_LAVA_EXCEPTIONS_HPP
#define OPENLDK_LAVA_EXCEPTIONS_HPP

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

#endif // OPENLDK_LAVA_EXCEPTIONS_HPP